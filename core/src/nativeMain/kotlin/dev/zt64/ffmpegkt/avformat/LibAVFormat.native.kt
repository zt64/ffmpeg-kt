package dev.zt64.ffmpegkt.avformat

import dev.zt64.ffmpegkt.FfmpegLibrary
import ffmpeg.*
import kotlinx.cinterop.toKString

public actual object LibAVFormat : FfmpegLibrary {
    public actual override val version: Int = avformat_version().toInt()
    public actual override val configuration: String = avformat_configuration()?.toKString().orEmpty()
    public actual override val license: String = avformat_license()?.toKString().orEmpty()

    public actual fun networkInit(): Int = avformat_network_init()
    public actual fun networkDeinit(): Int = avformat_network_deinit()
}