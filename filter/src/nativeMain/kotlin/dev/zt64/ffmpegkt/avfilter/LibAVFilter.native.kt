package dev.zt64.ffmpegkt.avfilter

import dev.zt64.ffmpegkt.FfmpegLibrary
import ffmpeg.avfilter_configuration
import ffmpeg.avfilter_license
import ffmpeg.avfilter_version
import kotlinx.cinterop.toKString

public actual object LibAVFilter : FfmpegLibrary {
    actual override val version: Int get() = avfilter_version().toInt()
    actual override val configuration: String get() = avfilter_configuration()!!.toKString()
    actual override val license: String get() = avfilter_license()!!.toKString()
}