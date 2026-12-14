package dev.zt64.ffmpegkt.avfilter

import dev.zt64.ffmpegkt.FfmpegLibrary
import org.bytedeco.ffmpeg.global.avfilter.*

public actual object LibAVFilter : FfmpegLibrary {
    actual override val version: Int = avfilter_version()
    actual override val configuration: String = avfilter_configuration().string
    actual override val license: String = avfilter_license().string
}