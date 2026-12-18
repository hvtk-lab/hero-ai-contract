package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.hero.HeroGender
import io.github.hvtklab.heroai.contract.social.model.RelationType
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ProvinceId
import kotlinx.serialization.Serializable

@Serializable
data class HeroSnapshot(
    val heroId: HeroId,
    val name: String,
    val factionId: FactionId? = null,
    val cityId: CityId? = null,
    val provinceId: ProvinceId? = null,
    val nativePlayerMetrics: RelationMetrics = RelationMetrics(),
    val playerRelation: RelationType = RelationType.STRANGER,
    val gender: HeroGender = HeroGender.UNKNOWN,
    val age: Int? = null,
    val traits: List<String> = emptyList(),
    val stats: HeroStats = HeroStats(),
    val isCivil: Boolean = false,
    val merit: Int = 0,
    val nativeRelations: Map<HeroId, RelationType> = emptyMap(),
    val historicalAffinity: Map<HeroId, Int> = emptyMap(),
    val isPlayerCrush: Boolean = false,
    val nativeSocial: NativeSocialDto? = null,
) {
    init {
        require(nativeSocial?.outgoingLevels?.containsKey(heroId) != true) { "self level" }
        require(nativeSocial?.rolesByPartner?.containsKey(heroId) != true) { "self role" }
        require(age == null || age >= 0) { "age must be non-negative" }
    }
}
