/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

/**
 * How finely lyrics are timed, from none to every word. Later values are finer. Store the [name],
 * never the position, and never rename a value.
 */
enum class LyricsSync {
    /** No timing, only the text. */
    NONE,

    /** Every line starts at a known time. */
    LINE,

    /** Every word of a line starts at a known time, like karaoke. */
    WORD,
}
