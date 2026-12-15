package io.github.hvtklab.heroai.contract.common

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class GameDateTest {
    @Test
    fun gameDayIsMonotonicAcross31DayMonthsAndYears() {
        val day30 = GameDate(year = 190, month = 1, day = 30)
        val day31 = GameDate(year = 190, month = 1, day = 31)
        val nextMonth = GameDate(year = 190, month = 2, day = 1)
        val nextYear = GameDate(year = 191, month = 1, day = 1)

        assertTrue(day31.gameDay > day30.gameDay)
        assertTrue(nextMonth.gameDay > day31.gameDay)
        assertTrue(nextYear.gameDay > nextMonth.gameDay)
        assertEquals(190 * 372 + 31, day31.gameDay)
    }

    @Test
    fun rejectsInvalidMonthOrDay() {
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 0, day = 1) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 13, day = 1) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 1, day = 0) }
        assertFailsWith<IllegalArgumentException> { GameDate(year = 190, month = 1, day = 32) }
    }
}
