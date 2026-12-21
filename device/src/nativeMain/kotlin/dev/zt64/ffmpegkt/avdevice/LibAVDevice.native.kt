package dev.zt64.ffmpegkt.avdevice

import dev.zt64.ffmpegkt.FfmpegLibrary
import dev.zt64.ffmpegkt.container.InputFormat
import dev.zt64.ffmpegkt.container.OutputFormat
import ffmpeg.*
import kotlinx.cinterop.*

public actual object LibAVDevice : FfmpegLibrary {
    public actual val audioInputDevices: List<InputFormat>
        get() = buildDeviceList(::av_input_audio_device_next, ::InputFormat)

    public actual val audioOutputDevices: List<OutputFormat>
        get() = buildDeviceList(::av_output_audio_device_next, ::OutputFormat)

    public actual val videoInputDevices: List<InputFormat>
        get() = buildDeviceList(::av_input_video_device_next, ::InputFormat)

    public actual val videoOutputDevices: List<OutputFormat>
        get() = buildDeviceList(::av_output_video_device_next, ::OutputFormat)

    public actual override val version: Int get() = avdevice_version().toInt()
    public actual override val configuration: String get() = avdevice_configuration()!!.toKString()
    public actual override val license: String get() = avdevice_license()!!.toKString()

    private inline fun <reified C : CPointed, W> buildDeviceList(
        crossinline next: (prev: CPointer<C>?) -> CPointer<C>?,
        crossinline wrap: (pointed: C) -> W
    ): List<W> = buildList {
        var current = next(null)
        while (current != null) {
            add(wrap(current.pointed))
            current = next(current)
        }
    }
}