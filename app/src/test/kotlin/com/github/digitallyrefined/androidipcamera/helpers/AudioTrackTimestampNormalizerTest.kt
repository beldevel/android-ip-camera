package com.github.digitallyrefined.androidipcamera.helpers

import org.junit.Assert.assertEquals
import org.junit.Test

class AudioTrackTimestampNormalizerTest {
    @Test
    fun `rebases audio timestamps independently of video clock origin`() {
        val normalizer = AudioTrackTimestampNormalizer(23_220L)

        assertEquals(0L, normalizer.normalize(40_000_000_000L))
        assertEquals(23_220L, normalizer.normalize(40_000_023_220L))
        assertEquals(46_440L, normalizer.normalize(40_000_046_440L))
    }

    @Test
    fun `keeps a full frame duration when source timestamp does not advance`() {
        val normalizer = AudioTrackTimestampNormalizer(23_220L)

        assertEquals(0L, normalizer.normalize(10_000L))
        assertEquals(23_220L, normalizer.normalize(10_000L))
        assertEquals(46_440L, normalizer.normalize(10_000L))
    }
}
