package io.github.hvtklab.heroai.contract.social.model

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class HeroPairTest {
    @Test
    fun ordersHeroIdsCanonicallyRegardlessOfArgumentOrder() {
        val p1 = HeroPair.of(HeroId("hero_liubei"), HeroId("hero_guanyu"))
        val p2 = HeroPair.of(HeroId("hero_guanyu"), HeroId("hero_liubei"))

        assertEquals(p1, p2)
        assertTrue(p1.heroA.value < p1.heroB.value)
    }

    @Test
    fun rejectsSelfPairing() {
        assertFailsWith<IllegalArgumentException> {
            HeroPair(HeroId("hero_caocao"), HeroId("hero_caocao"))
        }
    }
}
