package org.openeel.lib.webpub.resources.db

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.eygraber.uri.Uri
import io.ktor.http.Url
import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.openeel.lib.webpub.resources.db.school.opds.OpdsParentType
import org.openeel.lib.webpub.resources.db.shared.entities.LangMapEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsFeedMetadataEntity
import kotlin.time.Instant

@ProvidedTypeConverter
class WebpubResourcesTypeConverters(
    private val json: Json,
) {

    @TypeConverter
    fun fromStringList(value: List<String>?): String? = value?.let { json.encodeToString(it) }

    @TypeConverter
    fun toStringList(value: String?): List<String>? = value?.let { json.decodeFromString(it) }

    @TypeConverter
    fun fromLangMapTopParentType(value: LangMapEntity.TopParentType): Int = value.id

    @TypeConverter
    fun toLangMapTopParentType(value: Int): LangMapEntity.TopParentType =
        LangMapEntity.TopParentType.entries.first { it.id == value }

    @TypeConverter
    fun fromLangMapPropType(value: LangMapEntity.PropType): Int = value.id

    @TypeConverter
    fun toLangMapPropType(value: Int): LangMapEntity.PropType =
        LangMapEntity.PropType.entries.first { it.id == value }

    @TypeConverter
    fun fromOpdsParentType(value: OpdsParentType): Int = value.id

    @TypeConverter
    fun toOpdsParentType(value: Int): OpdsParentType = OpdsParentType.entries.first { it.id == value }

    @TypeConverter
    fun fromOpdsFeedMetadataPropType(value: OpdsFeedMetadataEntity.PropType): Int = value.id

    @TypeConverter
    fun toOpdsFeedMetadataPropType(value: Int): OpdsFeedMetadataEntity.PropType =
        OpdsFeedMetadataEntity.PropType.entries.first { it.id == value }

    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): String? = value?.toString()

    @TypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? = value?.let(LocalDateTime::parse)

    @TypeConverter
    fun fromUri(value: Uri?): String? = value?.toString()

    @TypeConverter
    fun toUri(value: String?): Uri? = value?.let(Uri::parse)

    @TypeConverter
    fun fromUrl(value: Url?): String? = value?.toString()

    @TypeConverter
    fun toUrl(value: String?): Url? = value?.let(::Url)

    @TypeConverter
    fun fromInstant(value: Instant?): Long? = value?.toEpochMilliseconds()

    @TypeConverter
    fun toInstant(value: Long?): Instant? = value?.let(Instant::fromEpochMilliseconds)
}
