package dev.zt64.ffmpegkt.swresample

import dev.zt64.ffmpegkt.FfmpegLibrary
import org.bytedeco.ffmpeg.global.swresample

public actual class LibSwResample : FfmpegLibrary {
    actual override val version: Int = swresample.swresample_version()
    actual override val configuration: String = swresample.swresample_configuration().string
    actual override val license: String = swresample.swresample_license().string
}