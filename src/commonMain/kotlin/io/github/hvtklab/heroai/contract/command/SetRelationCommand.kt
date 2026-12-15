package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.HeroRelationType
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("set_relation")
data class SetRelationCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val relationType: HeroRelationType,
) : ServerCommand
