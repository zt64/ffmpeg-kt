package dev.zt64.ffmpegkt.container

import dev.zt64.ffmpegkt.avutil.Dictionary
import dev.zt64.ffmpegkt.avutil.Frame
import dev.zt64.ffmpegkt.avutil.util.FfmpegException
import dev.zt64.ffmpegkt.avutil.toNative
import dev.zt64.ffmpegkt.avutil.util.checkError
import dev.zt64.ffmpegkt.avutil.util.checkTrue
import dev.zt64.ffmpegkt.codec.ERROR_AGAIN
import dev.zt64.ffmpegkt.codec.ERROR_EOF
import dev.zt64.ffmpegkt.codec.Packet
import ffmpeg.*
import kotlinx.cinterop.cValuesOf
import kotlinx.cinterop.pointed
import kotlinx.cinterop.ptr

public actual class InputContainer(ctx: NativeAVFormatContext2) : Container(ctx) {
    public actual inline val startTime: Long
        get() = native.start_time
    public actual inline val duration: Long
        get() = native.duration
    public actual inline val bitRate: Long
        get() = native.bit_rate

    init {
        val options: Dictionary? = null
        avformat_find_stream_info(ctx.ptr, cValuesOf(options?.toNative()?.ptr)).checkTrue()
    }

    public actual fun demux(maxPackets: Int): List<Packet> {
        return buildList {
            while (size < maxPackets) {
                try {
                    val nativePacket = av_packet_alloc()!!.apply {
                        av_read_frame(this@InputContainer.native.ptr, this).checkError()
                    }
                    add(Packet(nativePacket.pointed))
                } catch (e: FfmpegException) {
                    if (e.code == ERROR_EOF || e.code == ERROR_AGAIN) {
                        break
                    }
                    throw e
                }
            }
        }
    }

    public actual fun decode(): List<Frame> {
        return demux().map { packet -> packet.decode() }
    }

    public actual fun seek(offset: Int) {
        val streamIndex: Int = -1 // TODO: Expose stream index as parameter?
        val flags = AVSEEK_FLAG_ANY or AVSEEK_FLAG_BACKWARD

        av_seek_frame(native.ptr, streamIndex, offset.toLong(), flags).checkError()
    }

    actual override fun close() {
        // avformat_close_input(native) // TODO: Why does this segfault?
    }
}