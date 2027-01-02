package org.openeel.lib.webpub.resources

import org.openeel.lib.dataloadstate.DataReadyState
import org.openeel.lib.opds.model.Publication
import org.openeel.lib.webpub.resources.OpdsPublicationDataSource

interface OpdsPublicationDataSourceLocal: OpdsPublicationDataSource {

    suspend fun updateLocal(publication: DataReadyState<Publication>)

}