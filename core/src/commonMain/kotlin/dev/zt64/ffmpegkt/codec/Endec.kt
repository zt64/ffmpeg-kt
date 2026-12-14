package dev.zt64.ffmpegkt.codec

import dev.zt64.ffmpegkt.avutil.AudioFrame
import dev.zt64.ffmpegkt.avutil.Rational
import dev.zt64.ffmpegkt.avutil.VideoFrame
import dev.zt64.ffmpegkt.avutil.audio.ChannelLayout
import dev.zt64.ffmpegkt.avutil.audio.SampleFormat
import dev.zt64.ffmpegkt.avutil.hw.HWDeviceContext
import dev.zt64.ffmpegkt.avutil.video.PixelFormat

/**
 * Base class for audio encoders and decoders.
 *
 * Configure encoder properties before calling [open]. For decoders, these properties describe
 * the audio format known to the codec and may change as the stream is decoded.
 *
 * @param codec The audio codec associated with this context.
 */
public expect sealed class AudioCodecContext(codec: Codec) : CodecContext {
    /** The format of individual audio samples, including whether they are planar or packed. */
    public var sampleFmt: SampleFormat

    /** The number of samples per second, in Hz. */
    public var sampleRate: Int

    /** The number and arrangement of audio channels. */
    public var channelLayout: ChannelLayout

    /**
     * The number of samples per channel in an audio frame.
     *
     * For encoders, this is typically set by the codec when it is opened; a value of zero can
     * indicate that the encoder accepts variable-sized frames.
     */
    public var frameSize: Int

    /**
     * Receives the next decoded audio frame from the codec.
     *
     * @return The decoded frame, or `null` if the codec needs more input or has reached end of stream.
     */
    override fun decode(): AudioFrame?
}

/**
 * Base class for video encoders and decoders.
 *
 * Configure encoder properties before calling [open]. For decoders, these properties describe
 * the video format known to the codec and may change as the stream is decoded.
 *
 * @param codec The video codec associated with this context.
 * @param hwAccel An optional hardware device context used for codec acceleration.
 */
public expect sealed class VideoCodecContext(codec: Codec, hwAccel: HWDeviceContext? = null) : CodecContext {
    /** The pixel format of video frames. */
    public var pixFmt: PixelFormat

    /** The video frame width, in pixels. */
    public var width: Int

    /** The video frame height, in pixels. */
    public var height: Int

    /** The group-of-pictures size used by the encoder, in frames. */
    public var gopSize: Int

    /** The maximum number of B-frames between non-B-frames when encoding. */
    public var maxBFrames: Int

    /** The FFmpeg macroblock decision mode used by the encoder. */
    public var mbDecision: Int

    /** The video frame rate, in frames per second, expressed as a rational number. */
    public var framerate: Rational

    /**
     * Receives the next decoded video frame from the codec.
     *
     * @return The decoded frame, or `null` if the codec needs more input or has reached end of stream.
     */
    override fun decode(): VideoFrame?
}