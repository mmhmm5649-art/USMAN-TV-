package com.usmantv.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class QualityLabelTest {
    @Test fun unknownHeightShowsNoLabel() = assertNull(qualityLabel(null))
    @Test fun only4kWhenVerified() {
        assertEquals("4K", qualityLabel(2160))
        assertEquals("1080p", qualityLabel(1080))
        assertEquals("1080p", qualityLabel(1500)) // never rounds up to 4K
        assertEquals("720p", qualityLabel(720))
        assertEquals("480p", qualityLabel(480))
        assertEquals("360p", qualityLabel(360))
    }
}
