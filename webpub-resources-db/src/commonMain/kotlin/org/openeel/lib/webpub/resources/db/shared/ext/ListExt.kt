package org.openeel.lib.webpub.resources.db.shared.ext

fun <T> List<T>.takeIfNotEmpty(): List<T>? {
    return takeIf { it.isNotEmpty() }
}
