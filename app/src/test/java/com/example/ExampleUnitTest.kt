package com.example

import com.example.data.GameCatalog
import com.example.model.RoomId
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `all story missions have valid rooms, targets, and collectibles`() {
        val objectIds = GameCatalog.roomObjects.map { it.id }.toSet()
        val collectibleIds = GameCatalog.collectibles.map { it.id }.toSet()

        assertTrue(GameCatalog.missions.size >= 8)

        GameCatalog.missions.forEach { mission ->
            assertTrue(
                "Mission ${mission.id} target missing",
                mission.targetIds.all { it in objectIds }
            )
            mission.targetIds.forEach { targetId ->
                val obj = GameCatalog.roomObjects.first { it.id == targetId }
                assertEquals(
                    "Mission ${mission.id} target $targetId is in wrong room",
                    mission.roomId,
                    obj.roomId
                )
            }
            mission.rewardCollectibleId?.let { colId ->
                assertTrue("Missing collectible $colId", colId in collectibleIds)
            }
        }
    }

    @Test
    fun `all hidden objects reference valid container objects in the same room`() {
        val objectMap = GameCatalog.roomObjects.associateBy { it.id }
        GameCatalog.roomObjects.forEach { obj ->
            obj.hiddenInsideObjectId?.let { containerId ->
                val container = objectMap[containerId]
                assertNotNull("Container $containerId missing for ${obj.id}", container)
                assertEquals(obj.roomId, container?.roomId)
            }
        }
    }

    @Test
    fun `bonus mission generator works for all five rooms`() {
        RoomId.entries.forEachIndexed { idx, room ->
            val bonus = GameCatalog.generateBonusMission(room, idx)
            assertEquals(room, bonus.roomId)
            assertTrue(bonus.isBonusEndless)
            assertEquals(1, bonus.targetIds.size)
        }
    }
}
