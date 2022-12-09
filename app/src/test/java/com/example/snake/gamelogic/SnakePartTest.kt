package com.example.snake.gamelogic

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SnakePartTest {
    private val part = SnakePart(300, 300)

    @Test
    fun collidesWithinTheAccuracy() {
        assertTrue(part.checkPosConflict(300, 300, 30))
        assertTrue(part.checkPosConflict(330, 270, 30))
    }

    @Test
    fun doesNotCollideWithTheNextGridPosition() {
        assertFalse(part.checkPosConflict(360, 300, 30))
        assertFalse(part.checkPosConflict(300, 240, 30))
    }
}
