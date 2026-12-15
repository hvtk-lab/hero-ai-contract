package io.github.hvtklab.heroai.contract.common

import kotlinx.serialization.Serializable

@Serializable
data class GameDate(
    val year: Int,
    val month: Int,
    val day: Int,
) {
    init {
        require(month in 1..12) { "month must be in 1..12, got $month" }
        require(day in 1..31) { "day must be in 1..31, got $day" }
    }

    val gameDay: Int
        get() = year * 372 + (month - 1) * 31 + day

    val inWholeMonths: Int
        get() = year * 12 + (month - 1)
}
