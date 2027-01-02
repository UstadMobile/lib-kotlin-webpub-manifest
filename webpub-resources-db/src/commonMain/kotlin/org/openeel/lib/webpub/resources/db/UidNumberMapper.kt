package org.openeel.lib.webpub.resources.db

import org.openeel.libxxhash.XXStringHasher

fun interface UidNumberMapper {
    operator fun invoke(uid: String): Long
}

class XXHashUidNumberMapper(
    private val xxStringHasher: XXStringHasher,
) : UidNumberMapper {
    override fun invoke(uid: String): Long = xxStringHasher.hash(uid)
}
