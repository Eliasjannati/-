package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.example.model.RoomId
import com.example.model.SoundEffectType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

/**
 * Lightweight, 100% offline procedural audio synthesizer using Android AudioTrack.
 * Produces soft traditional Persian plucked music, courtyard birds, clock ticks,
 * tea pouring ambience, and playful cartoon SFX with zero external audio assets.
 */
class SoundEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var ambientJob: Job? = null
    private var isAppForeground = false

    @Volatile
    private var isMuted: Boolean = false
    @Volatile
    private var musicVolume: Float = 0.65f
    @Volatile
    private var sfxVolume: Float = 0.85f
    @Volatile
    private var currentRoom: RoomId = RoomId.LIVING_ROOM

    private val sampleRate = 22050
    private val sfxCache = mutableMapOf<SoundEffectType, ShortArray>()

    init {
        // Pre-synthesize tiny crisp cartoon SFX buffers off main thread
        scope.launch {
            runCatching {
                sfxCache[SoundEffectType.UI_CLICK] = synthClick()
                sfxCache[SoundEffectType.TAP_FUNNY] = synthCartoonPop()
                sfxCache[SoundEffectType.FOUND_TARGET] = synthPersianVictoryChime()
                sfxCache[SoundEffectType.TEA_POUR] = synthTeaPour()
                sfxCache[SoundEffectType.COIN] = synthCoinDing()
                sfxCache[SoundEffectType.SURPRISE] = synthSurpriseFanfare()
                sfxCache[SoundEffectType.CAT_MEOW] = synthCatMeow()
                sfxCache[SoundEffectType.UNLOCK] = synthRoomUnlock()
            }
        }
    }

    fun updateSettings(muted: Boolean, musicVol: Float, sfxVol: Float) {
        isMuted = muted
        musicVolume = musicVol.coerceIn(0f, 1f)
        sfxVolume = sfxVol.coerceIn(0f, 1f)
    }

    fun setCurrentRoom(roomId: RoomId) {
        currentRoom = roomId
    }

    fun onForegroundChanged(inForeground: Boolean) {
        isAppForeground = inForeground
        if (inForeground) {
            startAmbientLoop()
        } else {
            ambientJob?.cancel()
            ambientJob = null
        }
    }

    fun playSfx(type: SoundEffectType) {
        if (isMuted || sfxVolume <= 0.01f) return
        val buffer = sfxCache[type] ?: return
        scope.launch {
            playBuffer(buffer, sfxVolume)
        }
    }

    fun release() {
        ambientJob?.cancel()
        ambientJob = null
    }

    private fun startAmbientLoop() {
        if (ambientJob?.isActive == true) return
        ambientJob = scope.launch {
            // Persian Dastgah-inspired gentle santur notes (in Hz, D-based Shur / Esfahan feel)
            val melody = doubleArrayOf(
                293.66, 329.63, 349.23, 392.00, 440.00, 392.00, 349.23, 329.63,
                293.66, 349.23, 392.00, 440.00, 523.25, 440.00, 392.00, 349.23
            )
            var step = 0
            while (isActive && isAppForeground) {
                if (!isMuted && musicVolume > 0.02f) {
                    val noteHz = melody[step % melody.size]
                    val includeClockTick = (currentRoom == RoomId.LIVING_ROOM || currentRoom == RoomId.BEDROOM)
                    val includeBirds = (currentRoom == RoomId.COURTYARD)
                    val includeSimmer = (currentRoom == RoomId.KITCHEN)

                    val phrase = synthAmbientStep(
                        noteHz = noteHz,
                        tickClock = includeClockTick,
                        birdChirp = includeBirds && (step % 3 == 1),
                        samovarSimmer = includeSimmer,
                        step = step
                    )
                    playBuffer(phrase, musicVolume * 0.35f)
                }
                step++
                delay(920L)
            }
        }
    }

    private fun playBuffer(pcm: ShortArray, volume: Float) {
        runCatching {
            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            if (minBuf <= 0) return

            val byteSize = pcm.size * 2
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(maxOf(byteSize, minBuf))
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(pcm, 0, pcm.size)
            track.setVolume(volume.coerceIn(0f, 1f))
            track.play()

            val durationMs = (pcm.size * 1000L) / sampleRate
            Thread.sleep(durationMs + 40L)
            track.stop()
            track.release()
        }
    }

    private fun synthAmbientStep(
        noteHz: Double,
        tickClock: Boolean,
        birdChirp: Boolean,
        samovarSimmer: Boolean,
        step: Int
    ): ShortArray {
        val len = (sampleRate * 0.78).toInt()
        val out = ShortArray(len)
        val rng = Random(step * 131)
        val birdStart = (len * 0.35).toInt()
        val birdLen = (sampleRate * 0.16).toInt()

        for (i in 0 until len) {
            val t = i.toDouble() / sampleRate
            // Soft santur pluck: fundamental + warm 2nd harmonic with gentle exponential decay
            val env = exp(-t * 3.8) * (1.0 - exp(-t * 80.0))
            var sample = (sin(2.0 * PI * noteHz * t) * 0.7 +
                sin(2.0 * PI * noteHz * 2.0 * t) * 0.22) * env * 0.32

            // Gentle pendulum clock tick at start of step
            if (tickClock && i < (sampleRate * 0.035).toInt()) {
                val tickFreq = if (step % 2 == 0) 1150.0 else 920.0
                val tickEnv = exp(-t * 140.0)
                sample += sin(2.0 * PI * tickFreq * t) * tickEnv * 0.22
            }

            // Courtyard bird tweet
            if (birdChirp && i in birdStart until (birdStart + birdLen)) {
                val bt = (i - birdStart).toDouble() / sampleRate
                val chirpFreq = 2200.0 + 750.0 * sin(bt * 45.0)
                val bEnv = sin(PI * (i - birdStart).toDouble() / birdLen)
                sample += sin(2.0 * PI * chirpFreq * bt) * bEnv * 0.16
            }

            // Kitchen soft samovar simmer hiss
            if (samovarSimmer) {
                val noise = (rng.nextDouble() * 2.0 - 1.0) * 0.025
                sample += noise
            }

            out[i] = (sample.coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
        return out
    }

    private fun synthClick(): ShortArray {
        val len = (sampleRate * 0.045).toInt()
        return ShortArray(len) { i ->
            val t = i.toDouble() / sampleRate
            val env = exp(-t * 95.0)
            val s = sin(2.0 * PI * 680.0 * t) * env * 0.4
            (s * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthCartoonPop(): ShortArray {
        val len = (sampleRate * 0.12).toInt()
        return ShortArray(len) { i ->
            val t = i.toDouble() / sampleRate
            val freq = 320.0 + 480.0 * (i.toDouble() / len)
            val env = exp(-t * 22.0) * (1.0 - exp(-t * 120.0))
            val s = sin(2.0 * PI * freq * t) * env * 0.55
            (s * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthCoinDing(): ShortArray {
        val len = (sampleRate * 0.26).toInt()
        val half = len / 3
        return ShortArray(len) { i ->
            val t = i.toDouble() / sampleRate
            val freq = if (i < half) 987.77 else 1318.51
            val localT = if (i < half) t else (i - half).toDouble() / sampleRate
            val env = exp(-localT * 14.0)
            val s = (sin(2.0 * PI * freq * t) + 0.3 * sin(2.0 * PI * freq * 2.0 * t)) * env * 0.45
            (s.coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthPersianVictoryChime(): ShortArray {
        val notes = doubleArrayOf(392.00, 440.00, 523.25, 659.25)
        val noteLen = (sampleRate * 0.13).toInt()
        val tail = (sampleRate * 0.25).toInt()
        val total = notes.size * noteLen + tail
        val out = ShortArray(total)
        notes.forEachIndexed { idx, hz ->
            val start = idx * noteLen
            for (j in 0 until (noteLen + tail).coerceAtMost(total - start)) {
                val t = j.toDouble() / sampleRate
                val env = exp(-t * 7.5)
                val v = sin(2.0 * PI * hz * t) * env * 0.36
                val pos = start + j
                val mixed = out[pos] + (v * Short.MAX_VALUE).toInt()
                out[pos] = mixed.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
        }
        return out
    }

    private fun synthTeaPour(): ShortArray {
        val len = (sampleRate * 0.65).toInt()
        val rng = Random(42)
        var lp = 0.0
        return ShortArray(len) { i ->
            val t = i.toDouble() / sampleRate
            val progress = i.toDouble() / len
            // Filtered water pour + rising pitch cup fill resonance!
            val white = rng.nextDouble() * 2.0 - 1.0
            lp = lp * 0.75 + white * 0.25
            val cupFreq = 350.0 + 420.0 * progress
            val env = sin(PI * progress)
            val s = (lp * 0.55 + sin(2.0 * PI * cupFreq * t) * 0.18) * env * 0.55
            (s.coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthSurpriseFanfare(): ShortArray {
        val notes = doubleArrayOf(349.23, 440.00, 587.33, 698.46)
        val noteLen = (sampleRate * 0.09).toInt()
        val total = notes.size * noteLen + (sampleRate * 0.22).toInt()
        val out = ShortArray(total)
        notes.forEachIndexed { idx, hz ->
            val start = idx * noteLen
            for (j in 0 until (total - start)) {
                val t = j.toDouble() / sampleRate
                val env = exp(-t * 9.0)
                val v = (sin(2.0 * PI * hz * t) + 0.25 * sin(2.0 * PI * hz * 1.5 * t)) * env * 0.35
                val pos = start + j
                val mixed = out[pos] + (v * Short.MAX_VALUE).toInt()
                out[pos] = mixed.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
        }
        return out
    }

    private fun synthCatMeow(): ShortArray {
        val len = (sampleRate * 0.34).toInt()
        return ShortArray(len) { i ->
            val p = i.toDouble() / len
            val t = i.toDouble() / sampleRate
            // Rising then falling pitch curve for cute meow
            val freq = 520.0 + 380.0 * sin(PI * p) - 160.0 * p
            val env = sin(PI * p) * exp(-t * 2.5)
            val s = (sin(2.0 * PI * freq * t) * 0.7 + sin(2.0 * PI * freq * 2.0 * t) * 0.25) * env * 0.45
            (s.coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
    }

    private fun synthRoomUnlock(): ShortArray {
        val chord = doubleArrayOf(293.66, 369.99, 440.00, 587.33)
        val len = (sampleRate * 0.55).toInt()
        return ShortArray(len) { i ->
            val t = i.toDouble() / sampleRate
            val env = exp(-t * 4.5) * (1.0 - exp(-t * 60.0))
            var sum = 0.0
            for (hz in chord) {
                sum += sin(2.0 * PI * hz * t)
            }
            val s = (sum / chord.size) * env * 0.6
            (s.coerceIn(-0.95, 0.95) * Short.MAX_VALUE).toInt().toShort()
        }
    }
}
