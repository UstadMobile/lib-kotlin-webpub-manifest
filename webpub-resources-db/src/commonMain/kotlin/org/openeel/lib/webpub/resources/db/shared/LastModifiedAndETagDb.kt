package org.openeel.lib.webpub.resources.db.shared

data class LastModifiedAndETagDb(
    val lastModified: Long,
    val etag: String?,
)