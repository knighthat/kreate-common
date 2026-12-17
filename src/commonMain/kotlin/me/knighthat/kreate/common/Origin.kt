/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

package me.knighthat.kreate.common

/**
 * Where an item comes from. Store the [name], never the position, and never rename a value.
 *
 * New values are added over time, so a `when` over an origin needs an `else` branch.
 */
enum class Origin {
    /** Fetched from YouTube. */
    YOUTUBE,

    /** Found on the device. */
    LOCAL,

    /** Streamed from an OpenSubsonic server, like Navidrome. */
    OPEN_SUBSONIC,

    /** Streamed from a Jellyfin server. */
    JELLYFIN,
}
