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
        listOf("BETTER_LYRICS", "LYRICS_PLUS", "PAXSENIX", "KUGOU", "LRCLIB", "YOUTUBE", "OPEN_SUBSONIC", "FILE"),
        LyricsProvider.entries.map { it.name }
    )

    @Test
    fun albumListSortNames() = assertEquals(
        listOf(
            "NAME", "ARTISTS", "YEAR", "SONG_COUNT", "EXPLICIT", "ORIGIN", "BOOKMARKED_AT",
            "TOTAL_PLAY_TIME"
        ),
        AlbumListSort.entries.map { it.name }
    )

    @Test
    fun artistListSortNames() = assertEquals(
        listOf("NAME", "SONG_COUNT", "ORIGIN", "FOLLOW_SINCE", "TOTAL_PLAY_TIME"),
        ArtistListSort.entries.map { it.name }
    )

    @Test
    fun playlistListSortNames() = assertEquals(
        listOf("NAME", "ORIGIN", "MONTHLY", "CREATED_AT", "UPDATED_AT", "SONG_COUNT"),
        PlaylistListSort.entries.map { it.name }
    )

    @Test
    fun playlistSongSortNames() = assertEquals(
        listOf(
            "POSITION", "NAME", "ARTISTS", "ALBUM", "ALBUM_POSITION", "DURATION", "EXPLICIT",
            "ORIGIN", "LIKED_AT", "TOTAL_PLAY_TIME", "RELATIVE_PLAY_TIME"
        ),
        PlaylistSongSort.entries.map { it.name }
    )
}
