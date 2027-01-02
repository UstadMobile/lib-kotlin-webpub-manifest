package org.openeel.lib.webpub.resources.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import org.openeel.lib.webpub.resources.db.shared.daos.LangMapEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.OpdsFeedEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.OpdsFeedMetadataEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.OpdsGroupEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.OpdsPublicationEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.ReadiumLinkEntityDao
import org.openeel.lib.webpub.resources.db.school.opds.daos.ReadiumSubjectEntityDao
import org.openeel.lib.webpub.resources.db.shared.entities.LangMapEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsFacetEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsFeedEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsFeedMetadataEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsGroupEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.OpdsPublicationEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.ReadiumLinkEntity
import org.openeel.lib.webpub.resources.db.school.opds.entities.ReadiumSubjectEntity

@Database(
    entities = [
        LangMapEntity::class,
        OpdsFacetEntity::class,
        OpdsFeedEntity::class,
        OpdsFeedMetadataEntity::class,
        OpdsGroupEntity::class,
        OpdsPublicationEntity::class,
        ReadiumLinkEntity::class,
        ReadiumSubjectEntity::class,
    ],
    version = 1,
)
@TypeConverters(WebpubResourcesTypeConverters::class)
@ConstructedBy(WebpubResourcesDatabaseConstructor::class)
abstract class WebpubResourcesDatabase : RoomDatabase() {

    abstract fun getLangMapEntityDao(): LangMapEntityDao

    abstract fun getOpdsFeedEntityDao(): OpdsFeedEntityDao

    abstract fun getOpdsFeedMetadataEntityDao(): OpdsFeedMetadataEntityDao

    abstract fun getOpdsGroupEntityDao(): OpdsGroupEntityDao

    abstract fun getOpdsPublicationEntityDao(): OpdsPublicationEntityDao

    abstract fun getReadiumLinkEntityDao(): ReadiumLinkEntityDao

    abstract fun getReadiumSubjectEntityDao(): ReadiumSubjectEntityDao

    companion object {
        val TABLE_IDS = listOf(
            OpdsFacetEntity.TABLE_ID,
            OpdsFeedEntity.TABLE_ID,
            OpdsGroupEntity.TABLE_ID,
            OpdsPublicationEntity.TABLE_ID,
            ReadiumLinkEntity.TABLE_ID,
            ReadiumSubjectEntity.TABLE_ID,
        )
    }
}

@Suppress(
    "NO_ACTUAL_FOR_EXPECT",
    "EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING",
    "KotlinNoActualForExpect",
    "RedundantSuppression",
)
expect object WebpubResourcesDatabaseConstructor : RoomDatabaseConstructor<WebpubResourcesDatabase> {
    override fun initialize(): WebpubResourcesDatabase
}
