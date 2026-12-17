package dev.zt64.ffmpegkt.swresample

import dev.zt64.ffmpegkt.FfmpegLibrary

public expect class LibSwResample : FfmpegLibrary {
    override val version: Int
    override val configuration: String
    override val license: String
}