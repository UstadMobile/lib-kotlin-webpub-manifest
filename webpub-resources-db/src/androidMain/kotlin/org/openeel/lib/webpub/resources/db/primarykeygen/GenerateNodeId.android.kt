package org.openeel.lib.webpub.resources.db.primarykeygen

import kotlin.random.Random

actual fun generateDoorNodeId(maxNodeId: Int): Int {
    return Random.nextInt(0, maxNodeId)
}
