package org.openeel.lib.webpub.resources.db.opds

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.ktor.http.Url
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.Rule
import org.junit.rules.TemporaryFolder
import org.openeel.lib.dataloadstate.DataLoadMetaInfo
import org.openeel.lib.dataloadstate.DataLoadParams
import org.openeel.lib.dataloadstate.DataReadyState
import org.openeel.lib.dataloadstate.ext.dataOrNull
import org.openeel.lib.opds.model.Publication
import org.openeel.lib.webpub.resources.db.WebpubResourcesDatabase
import org.openeel.lib.webpub.resources.db.WebpubResourcesTypeConverters
import org.openeel.lib.webpub.resources.db.XXHashUidNumberMapper
import org.openeel.lib.webpub.resources.db.OpdsPublicationDataSourceDb
import org.openeel.lib.webpub.resources.db.primarykeygen.PrimaryKeyGenerator
import org.openeel.libxxhash.jvmimpl.XXStringHasherCommonJvm
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class TestOpdsStorage {

    @JvmField
    @Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun givenOpdsData_whenStoredInDbAndRetrieved_thenMatches() = runBlocking {
        val json = Json { encodeDefaults = false }
        val pubUrl = Url("http://localhost:8098/lesson001.json")
        val publication = json.decodeFromString(
            Publication.serializer(),
            this::class.java.getResourceAsStream(
                "/world/respect/datalayer/db/opds/adapters/lesson001.json"
            )!!.bufferedReader().use { it.readText() },
        )
        val dbFile = temporaryFolder.newFile("webpub-resources.db")
        val db = Room.databaseBuilder<WebpubResourcesDatabase>(dbFile.absolutePath)
            .setDriver(BundledSQLiteDriver())
            .addTypeConverter(WebpubResourcesTypeConverters(json))
            .build()

        try {
            val opdsPublicationDataSource = OpdsPublicationDataSourceDb(
                schoolDatabase = db,
                json = json,
                uidNumberMapper = XXHashUidNumberMapper(XXStringHasherCommonJvm()),
                primaryKeyGenerator = PrimaryKeyGenerator(WebpubResourcesDatabase.TABLE_IDS),
            )
            opdsPublicationDataSource.updateLocal(
                DataReadyState(
                    data = publication,
                    metaInfo = DataLoadMetaInfo(url = pubUrl),
                )
            )

            val loadedPublication = opdsPublicationDataSource.getByUrl(
                url = pubUrl,
                params = DataLoadParams(),
            ).dataOrNull()

            assertNotNull(loadedPublication)
            assertEquals(publication.metadata.title, loadedPublication.metadata.title)
            assertEquals(publication.metadata.identifier, loadedPublication.metadata.identifier)
            assertEquals(publication.metadata.subject, loadedPublication.metadata.subject)
            assertEquals(publication.links, loadedPublication.links)
            assertEquals(publication.images, loadedPublication.images)
        } finally {
            db.close()
        }
    }
}
