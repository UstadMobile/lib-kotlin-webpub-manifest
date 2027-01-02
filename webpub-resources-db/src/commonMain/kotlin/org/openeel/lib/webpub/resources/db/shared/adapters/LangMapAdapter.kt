package org.openeel.lib.webpub.resources.db.shared.adapters

import org.openeel.lib.opds.model.LangMap
import org.openeel.lib.opds.model.LangMapObjectValue
import org.openeel.lib.opds.model.LangMapStringValue
import org.openeel.lib.webpub.resources.db.shared.entities.LangMapEntity

fun LangMap.asEntities(
    lmeTopParentType: LangMapEntity.TopParentType,
    lmeTopParentUid1: Long,
    lmeTopParentUid2: Long = 0,
    lmePropFk: Long,
    lmePropType: LangMapEntity.PropType,
): List<LangMapEntity> = when (this) {
    is LangMapStringValue -> listOf(
        LangMapEntity(
            lmeTopParentType = lmeTopParentType,
            lmeTopParentUid1 = lmeTopParentUid1,
            lmeTopParentUid2 = lmeTopParentUid2,
            lmePropType = lmePropType,
            lmePropFk = lmePropFk,
            lmeLang = LangMapEntity.LANG_NONE,
            lmeRegion = null,
            lmeValue = value,
        )
    )
    is LangMapObjectValue -> map.map { (key, value) ->
        val (language, region) = if (key.contains('-')) {
            key.split('-', limit = 2).let { it.first() to it.getOrNull(1) }
        } else {
            key to null
        }
        LangMapEntity(
            lmeTopParentType = lmeTopParentType,
            lmeTopParentUid1 = lmeTopParentUid1,
            lmeTopParentUid2 = lmeTopParentUid2,
            lmePropType = lmePropType,
            lmePropFk = lmePropFk,
            lmeLang = language,
            lmeRegion = region,
            lmeValue = value,
        )
    }
}

fun List<LangMapEntity>.toModel(): LangMap = if (size == 1 && first().lmeLang == LangMapEntity.LANG_NONE) {
    LangMapStringValue(first().lmeValue)
} else {
    LangMapObjectValue(associate { entity ->
        val key = entity.lmeLang + (entity.lmeRegion?.let { "-$it" } ?: "")
        key to entity.lmeValue
    })
}
