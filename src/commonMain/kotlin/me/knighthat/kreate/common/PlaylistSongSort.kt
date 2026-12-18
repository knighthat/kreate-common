/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

/**
 * What the songs of a playlist are sorted by, see `Preferences.LOCAL_PLAYLIST_SORT`, where several
 * of them come in order of priority. Stored by name, so never rename a value. Songs that tie come
 * in the order they were added to the playlist, which turns around with the direction.
 */
enum class PlaylistSongSort {
    /**
     * Where the playlist itself puts them, the order they can be moved in. No two songs tie, so
     * what comes after it never counts; the sheet leaves it out, an empty list is this.
     */
    POSITION,

    /** The title, without regard to case. */
    NAME,

    /** The artists' names, without regard to case. */
    ARTISTS,

    /** The title of the album, without regard to case. */
    ALBUM,

    /** The place of the song in its album. */
    ALBUM_POSITION,

    /** The length of the song. */
    DURATION,

    /** Whether the song is explicit. */
    EXPLICIT,

    /** Where the song comes from, by the source's name. */
    ORIGIN,

    /** When the user liked the song. */
    LIKED_AT,

    /** How long the user listened to the song, over every play. Read from the play history. */
    TOTAL_PLAY_TIME,

    /**
     * How many times the user listened to the song: the time spent over its length, as Statistics
     * counts a listen (a listen per play while the length is unknown). Read from the play history.
     */
    RELATIVE_PLAY_TIME;

    /** Whether the order is read from the play history, which takes longer than a column. */
    val readsHistory: Boolean get() = this == TOTAL_PLAY_TIME || this == RELATIVE_PLAY_TIME
}
