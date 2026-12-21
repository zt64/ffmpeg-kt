package dev.zt64.ffmpegkt

import dev.zt64.ffmpegkt.container.Container
import dev.zt64.ffmpegkt.test.TestResources
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertTrue

class JvmContainerTest {
    @Test
    fun testOpenInputFromInputStream() = runTest {
        val bais = TestResources.RESOURCE_1.readBytes().inputStream()

        Container.openInput(bais).use { input ->
            assertTrue(input.streams.audio.isNotEmpty(), "Expected at least one audio stream")
            assertTrue(input.streams.video.isNotEmpty(), "Expected at least one video stream")
        }
    }
}