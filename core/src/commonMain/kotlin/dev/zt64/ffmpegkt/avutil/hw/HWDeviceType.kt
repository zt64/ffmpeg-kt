package dev.zt64.ffmpegkt.avutil.hw

import kotlin.jvm.JvmInline

/**
 * Hw device type
 */
@JvmInline
public value class HWDeviceType @PublishedApi internal constructor(
    @PublishedApi
    internal val num: Int
) {
    public companion object {
        public val NONE: HWDeviceType = HWDeviceType(0)
        public val VDPAU: HWDeviceType = HWDeviceType(1)
        public val CUDA: HWDeviceType = HWDeviceType(2)
        public val VAAPI: HWDeviceType = HWDeviceType(3)
        public val DXVA2: HWDeviceType = HWDeviceType(4)
        public val QSV: HWDeviceType = HWDeviceType(5)
        public val VIDEOTOOLBOX: HWDeviceType = HWDeviceType(6)
        public val D3D11VA: HWDeviceType = HWDeviceType(7)
        public val DRM: HWDeviceType = HWDeviceType(8)
        public val OPENCL: HWDeviceType = HWDeviceType(9)
        public val MEDIACODEC: HWDeviceType = HWDeviceType(10)
        public val VULKAN: HWDeviceType = HWDeviceType(11)
        public val D3D12VA: HWDeviceType = HWDeviceType(12)
    }
}

public expect val HWDeviceType.name: String?

public expect fun HWDeviceType.Companion.findTypeByName(name: String): HWDeviceType?