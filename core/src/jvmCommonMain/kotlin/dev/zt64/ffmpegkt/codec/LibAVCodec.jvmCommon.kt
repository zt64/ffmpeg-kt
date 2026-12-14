package dev.zt64.ffmpegkt.codec

import dev.zt64.ffmpegkt.FfmpegLibrary
import org.bytedeco.ffmpeg.global.avcodec.*

public actual object LibAVCodec : FfmpegLibrary {
    public actual override val version: Int = avcodec_version()
    public actual override val configuration: String = avcodec_configuration().string
    public actual override val license: String = avcodec_license().string
}