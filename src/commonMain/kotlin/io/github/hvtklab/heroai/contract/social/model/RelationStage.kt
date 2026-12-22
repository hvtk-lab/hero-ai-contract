package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/** Paths describe the observed stage. They do not imply an allowed transition. */
@Serializable
enum class RelationStage(val path: RelationPath?) {
    UNKNOWN(null),
    NONE(RelationPath.NONE),

    FRIEND(RelationPath.FRIENDSHIP),
    GOOD_FRIEND(RelationPath.FRIENDSHIP),
    BEST_FRIEND(RelationPath.FRIENDSHIP),

    OPPOSITE_SEX_FRIEND(RelationPath.OPPOSITE_SEX_FRIENDSHIP),
    OPPOSITE_SEX_GOOD_FRIEND(RelationPath.OPPOSITE_SEX_FRIENDSHIP),
    OPPOSITE_SEX_BEST_FRIEND(RelationPath.OPPOSITE_SEX_FRIENDSHIP),

    BROTHER(RelationPath.SWORN_BROTHERHOOD),
    GOOD_BROTHER(RelationPath.SWORN_BROTHERHOOD),
    BEST_BROTHER(RelationPath.SWORN_BROTHERHOOD),

    GIRLFRIEND(RelationPath.ROMANCE),
    COUPLE(RelationPath.ROMANCE),
    SOULMATE(RelationPath.ROMANCE),
    LOVE_UNTIL_DEATH(RelationPath.ROMANCE),
    LOVER(RelationPath.ROMANCE),

    SAME_BLOOD(RelationPath.BLOOD_RELATION),
    SAME_BLOOD_BETTER(RelationPath.BLOOD_RELATION),
    SAME_BLOOD_BEST(RelationPath.BLOOD_RELATION),
}
