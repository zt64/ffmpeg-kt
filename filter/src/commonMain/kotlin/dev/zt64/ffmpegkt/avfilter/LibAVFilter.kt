package dev.zt64.ffmpegkt.avfilter

import dev.zt64.ffmpegkt.FfmpegLibrary

/**
 * A wrapper object for the FFmpeg libavfilter library.
 */
public expect object LibAVFilter : FfmpegLibrary {
    override val version: Int
    override val configuration: String
    override val license: String
}