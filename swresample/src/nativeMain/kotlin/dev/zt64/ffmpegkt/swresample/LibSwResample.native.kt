package dev.zt64.ffmpegkt.swresample

import dev.zt64.ffmpegkt.FfmpegLibrary
import ffmpeg.swresample_configuration
import ffmpeg.swresample_license
import ffmpeg.swresample_version
import kotlinx.cinterop.toKString

public actual class LibSwResample : FfmpegLibrary {
    actual override val version: Int get() = swresample_version().toInt()
    actual override val configuration: String get() = swresample_configuration()!!.toKString()
    actual override val license: String get() = swresample_license()!!.toKString()
}
