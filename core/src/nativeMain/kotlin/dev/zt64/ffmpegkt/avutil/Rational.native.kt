package dev.zt64.ffmpegkt.avutil

import ffmpeg.AVRational
import kotlinx.cinterop.CValue
import kotlinx.cinterop.cValue

public fun Rational(native: AVRational): Rational {
    return Rational(native.num, native.den)
}

internal fun Rational.toNative(): CValue<AVRational> = cValue {
    num = this@toNative.num
    den = this@toNative.den
}