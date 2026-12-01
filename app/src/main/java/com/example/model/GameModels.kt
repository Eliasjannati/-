package com.example.model

enum class GameScreen {
    SPLASH,
    HOME,
    ROOM_MAP,
    GAMEPLAY,
    REWARDS,
    SETTINGS
}

enum class RoomId(
    val titleFa: String,
    val subtitleFa: String,
    val unlockCost: Int,
    val badgeText: String
) {
    LIVING_ROOM(
        titleFa = "اتاق نشیمن",
        subtitleFa = "فرش لاکی، ساعت پاندولی و تلویزیون قدیمی",
        unlockCost = 0,
        badgeText = "نشیمن"
    ),
    KITCHEN(
        titleFa = "آشپزخانه",
        subtitleFa = "سماور جوشان، کلوچه خانگی و بوی زعفران",
        unlockCost = 0,
        badgeText = "آشپزخانه"
    ),
    BEDROOM(
        titleFa = "اتاق خواب مادربزرگ",
        subtitleFa = "لحاف چهل‌تیکه، صندوقچه جهاز و کاموا",
        unlockCost = 80,
        badgeText = "اتاق خواب"
    ),
    COURTYARD(
        titleFa = "حیاط باصفا",
        subtitleFa = "حوض فیروزه‌ای، ماهی قرمز و پیشی ملوس",
        unlockCost = 120,
        badgeText = "حیاط"
    ),
    STORAGE(
        titleFa = "انباری اسرارآمیز",
        subtitleFa = "فانوس قدیمی، ترشی‌ها و گنجینه خاطرات",
        unlockCost = 160,
        badgeText = "انباری"
    )
}

enum class ObjectVisualType {
    // Living Room
    SOFA_CUSHION,
    ARMCHAIR,
    VINTAGE_TV,
    WALL_CLOCK,
    VINTAGE_RADIO,
    GERANIUM_POT,
    FAMILY_PHOTO,
    BOOKSHELF,
    GLASSES,
    TV_REMOTE,

    // Kitchen
    SAMOVAR,
    TEAPOT_TRAY,
    RETRO_FRIDGE,
    WOODEN_CABINET,
    COOKIE_JAR,
    COPPER_POT,
    POMEGRANATE_BOWL,
    SPICE_JARS,

    // Bedroom
    PATCHWORK_BED,
    DOWRY_CHEST,
    VANITY_MIRROR,
    PRAYER_RUG,
    YARN_BASKET,
    KNITTING_NEEDLES,
    SLIPPERS,

    // Courtyard
    TURQUOISE_POOL,
    WATERMELON,
    WOODEN_TAKHT,
    POMEGRANATE_TREE,
    NAUGHTY_CAT,
    WATERING_CAN,
    SECRET_KEY,

    // Storage
    VINTAGE_TRUNK,
    PICKLE_JARS,
    COPPER_LANTERN,
    GRAMOPHONE,
    ROLLED_RUG,
    COBWEB,
    MEMORY_ALBUM,

    // Shared / Bonus
    WALNUT,
    GRANDMA_NPC,
    GIFT_BOX
}

enum class SoundEffectType {
    UI_CLICK,
    TAP_FUNNY,
    FOUND_TARGET,
    TEA_POUR,
    COIN,
    SURPRISE,
    CAT_MEOW,
    UNLOCK
}

enum class MissionTargetType {
    FIND_ITEM,
    MAKE_AND_SERVE_TEA,
    COLLECT_WALNUTS
}

data class RoomObject(
    val id: String,
    val roomId: RoomId,
    val labelFa: String,
    val xFraction: Float,
    val yFraction: Float,
    val visualType: ObjectVisualType,
    val tapQuips: List<String>,
    val soundEffect: SoundEffectType = SoundEffectType.TAP_FUNNY,
    val hiddenInsideObjectId: String? = null,
    val collectibleId: String? = null,
    val isInteractiveDecor: Boolean = true
)

data class Mission(
    val id: String,
    val order: Int,
    val titleFa: String,
    val descriptionFa: String,
    val hintFa: String,
    val roomId: RoomId,
    val targetType: MissionTargetType,
    val targetIds: List<String>,
    val rewardCoins: Int,
    val rewardCollectibleId: String? = null,
    val isBonusEndless: Boolean = false
)

data class CollectibleItem(
    val id: String,
    val nameFa: String,
    val storyFa: String,
    val visualType: ObjectVisualType,
    val rarityFa: String
)

data class AchievementBadge(
    val id: String,
    val titleFa: String,
    val descriptionFa: String,
    val rewardCoins: Int,
    val targetCount: Int
)

enum class SurpriseVisual {
    GRANDMA_SURPRISED,
    NAUGHTY_CAT,
    GRANDMA_WISDOM,
    TV_STATIC,
    HIDDEN_GIFT
}

data class GrandmaSurprise(
    val id: String,
    val titleFa: String,
    val messageFa: String,
    val bonusCoins: Int,
    val visual: SurpriseVisual
)

data class LeaderboardEntry(
    val nameFa: String,
    val titleFa: String,
    val score: Int,
    val isPlayer: Boolean = false
)

data class ReactionBubble(
    val id: Long,
    val objectId: String,
    val textFa: String,
    val xFraction: Float,
    val yFraction: Float,
    val isSuccess: Boolean = false
)

data class CoinBurst(
    val id: Long,
    val amount: Int,
    val xFraction: Float,
    val yFraction: Float
)

data class MissionCompletionResult(
    val mission: Mission,
    val earnedCoins: Int,
    val stars: Int,
    val elapsedSeconds: Int,
    val unlockedCollectible: CollectibleItem?,
    val newlyUnlockedBadges: List<AchievementBadge>
)

data class GameProgress(
    val coins: Int = 60,
    val unlockedRooms: Set<RoomId> = setOf(RoomId.LIVING_ROOM, RoomId.KITCHEN),
    val completedMissionIds: Set<String> = emptySet(),
    val missionStars: Map<String, Int> = emptyMap(),
    val collectedItemIds: Set<String> = emptySet(),
    val unlockedBadgeIds: Set<String> = emptySet(),
    val totalObjectsTapped: Int = 0,
    val totalSurprisesTriggered: Int = 0,
    val totalWalnutsFound: Int = 0,
    val totalTeaPoured: Int = 0,
    val lastDailyClaimEpochDay: Long = -1L,
    val dailyStreak: Int = 0,
    val isMuted: Boolean = false,
    val musicVolume: Float = 0.65f,
    val sfxVolume: Float = 0.85f,
    val totalScore: Int = 0
)
