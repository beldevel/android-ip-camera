package com.github.digitallyrefined.androidipcamera.helpers

/** Rebase one encoded audio track to zero without assuming it shares the video clock origin. */
internal class AudioTrackTimestampNormalizer(private val frameDurationUs: Long) {
    private var firstPtsUs: Long? = null
    private var lastPtsUs = -1L

    fun normalize(ptsUs: Long): Long {
        val first = firstPtsUs ?: ptsUs.also { firstPtsUs = it }
        var normalizedPts = maxOf(0L, ptsUs - first)
        if (normalizedPts <= lastPtsUs) normalizedPts = lastPtsUs + frameDurationUs
        lastPtsUs = normalizedPts
        return normalizedPts
    }
}
