package com.example.snake.gamelogic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FoodTest {
    private val fieldSize = 30

    @Test
    fun foodAppearsInsideTheFieldAndOnTheGrid() {
        repeat(1000) {
            val food = Food(1080, 1920, fieldSize)
            assertTrue(food.posX in 1 until 1080)
            assertTrue(food.posY in 1 until 1920)
            assertEquals(0, food.posX % fieldSize)
            assertEquals(0, food.posY % fieldSize)
        }
    }

    @Test
    fun foodIsEatenOnlyWhenTheHeadTouchesIt() {
        val food = Food(1080, 1920, fieldSize)
        assertTrue(food.checkTouchSnakeHead(food.posX, food.posY))
        assertTrue(food.checkTouchSnakeHead(food.posX + fieldSize, food.posY - fieldSize))
        assertFalse(food.checkTouchSnakeHead(food.posX + fieldSize + 1, food.posY))
        assertFalse(food.checkTouchSnakeHead(food.posX, food.posY - fieldSize - 1))
    }
}
