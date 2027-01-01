/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

/**
 * Where lyrics are fetched from. Store the [name], never the position, and never rename a value.
 *
 * The order is the one sources are asked in when every source is searched: the ones that time
 * lyrics per word first, so a search stops sooner. [FILE] has no source and is never asked.
 *
 * New values are added over time, so a `when` over a provider needs an `else` branch.
 */
enum class LyricsProvider {
    /** The server of the Better Lyrics extension: Apple Music's lyrics, mostly per word. */
    BETTER_LYRICS,

    /** LyricsPlus, the server of the YouLy+ extension: mostly per word. */
    LYRICS_PLUS,

    /** Paxsenix's Lyrically API: Apple Music's lyrics, mostly per word. */
    PAXSENIX,

    /** KuGou, a Chinese music service: per word. */
    KUGOU,

    /** LRCLIB, a free database of lyrics: plain or per line. */
    LRCLIB,

    /** YouTube Music, for its own songs: plain. */
    YOUTUBE,

    /** The OpenSubsonic server, for its own songs: per line when the server has them timed. */
    OPEN_SUBSONIC,

    /**
     * A file the user imported for the song: plain text, LRC, enhanced LRC or TTML. Not a source
     * that is asked, the lyrics are only ever stored.
     */
    FILE,
}
