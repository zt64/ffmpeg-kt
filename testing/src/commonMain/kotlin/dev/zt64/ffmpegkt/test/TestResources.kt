package dev.zt64.ffmpegkt.test

import com.goncalossilva.resources.Resource

internal expect val testResourcePrefix: String

object TestResources {
    val RESOURCE_1 = Resource("${testResourcePrefix}video/Big_Buck_Bunny_1080_10s_5MB.mp4")
    val MPEG_1_VIDEO = Resource("${testResourcePrefix}video/sample_640x360.mpeg")
    val WAV_AUDIO = Resource("${testResourcePrefix}audio/Dreaming-of-you_fma-145627_001_00-00-01.mp2")
}