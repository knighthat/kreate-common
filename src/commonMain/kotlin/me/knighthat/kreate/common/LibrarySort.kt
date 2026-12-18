/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

/**
 * What the Albums tab is sorted by, see `Preferences.HOME_ALBUMS_SORT`, where several of them come
 * in order of priority. Stored by name, so never rename a value. Albums that tie come by title.
 */
enum class AlbumListSort {
    /** The title, without regard to case. */
    NAME,

    /** The artists' names, without regard to case. */
    ARTISTS,

    /** The year it came out. */
    YEAR,

    /** How many songs of the album the library knows. */
    SONG_COUNT,

    /** Whether it is marked explicit. */
    EXPLICIT,

    /** Where it comes from, by the origin's name. */
    ORIGIN,

    /** When the user bookmarked it. */
    BOOKMARKED_AT,

    /** How long the user listened to the album's songs in all, from the play history. */
    TOTAL_PLAY_TIME;

    /** Whether the order reads the play history, which changes while a song plays. */
    val readsHistory: Boolean get() = this == TOTAL_PLAY_TIME
}

/**
 * What the Artists tab is sorted by, see `Preferences.HOME_ARTISTS_SORT`, where several of them
 * come in order of priority. Stored by name, so never rename a value. Artists that tie come by
 * name.
 */
enum class ArtistListSort {
    /** The name, without regard to case. */
    NAME,

    /** How many songs of the artist the library knows. */
    SONG_COUNT,

    /** Where it comes from, by the origin's name. */
    ORIGIN,

    /** When the user followed the artist. */
    FOLLOW_SINCE,

    /** How long the user listened to the artist's songs in all, from the play history. */
    TOTAL_PLAY_TIME;

    /** Whether the order reads the play history, which changes while a song plays. */
    val readsHistory: Boolean get() = this == TOTAL_PLAY_TIME
}

/**
 * What the Playlists tab is sorted by, see `Preferences.HOME_PLAYLISTS_SORT`, where several of
 * them come in order of priority. Stored by name, so never rename a value. Pinned playlists stay
 * first whatever the order, and playlists that tie come by name.
 */
enum class PlaylistListSort {
    /** The name, without regard to case. */
    NAME,

    /** Where it comes from, by the origin's name. */
    ORIGIN,

    /** Whether it is a monthly playlist. */
    MONTHLY,

    /** When the playlist was made. */
    CREATED_AT,

    /** When its songs or details last changed. */
    UPDATED_AT,

    /** How many songs it holds. */
    SONG_COUNT,
}
