/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

import kotlin.test.Test
import kotlin.test.assertEquals

/** Apps store these names, so a rename or a reorder must fail here before it ships. */
class NamesTest {

    @Test
    fun originNames() = assertEquals(
        listOf("YOUTUBE", "LOCAL", "OPEN_SUBSONIC", "JELLYFIN"),
        Origin.entries.map { it.name }
    )

    @Test
    fun lyricsSyncNamesGetFiner() = assertEquals(
        listOf("NONE", "LINE", "WORD"),
        LyricsSync.entries.map { it.name }
    )

    @Test
    fun lyricsProviderNamesKeepTheSearchOrder() = assertEquals(
        listOf("BETTER_LYRICS", "LYRICS_PLUS", "LRCLIB", "YOUTUBE", "OPEN_SUBSONIC", "FILE"),
        LyricsProvider.entries.map { it.name }
    )
}
