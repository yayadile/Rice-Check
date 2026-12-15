package com.yayadile.ricecheck.ml

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QualityMappingTest {

    @Test
    fun `applies the approved formula`() {
        // utuh, patah, menir, gabah, batu
        val metrics = QualityMapping.fromCounts(intArrayOf(7, 9, 5, 4, 3))
        // grain = 21 -> whole 33, broken 67; total = 28 -> score 25
        assertEquals(33, metrics.wholeGrainPct)
        assertEquals(67, metrics.brokenPct)
        assertEquals(25, metrics.qualityScore)
    }

    @Test
    fun `only foreign objects still yields a score`() {
        val metrics = QualityMapping.fromCounts(intArrayOf(0, 0, 0, 2, 2))
        assertEquals(0, metrics.wholeGrainPct)
        assertEquals(0, metrics.brokenPct)
        assertEquals(0, metrics.qualityScore)
    }

    @Test
    fun `grain count ignores gabah and batu`() {
        // utuh, patah, menir, gabah, batu
        assertEquals(21, QualityMapping.grainCount(intArrayOf(7, 9, 5, 4, 3)))
        assertEquals(0, QualityMapping.grainCount(intArrayOf(0, 0, 0, 8, 8)))
    }

    @Test
    fun `threshold is ten rice grains`() {
        // 9 grains -> not rice
        assertFalse(QualityMapping.isRice(intArrayOf(4, 3, 2, 5, 5)))
        // exactly 10 -> rice
        assertTrue(QualityMapping.isRice(intArrayOf(4, 3, 3, 0, 0)))
        // 10 but split across all edible classes
        assertTrue(QualityMapping.isRice(intArrayOf(3, 4, 3, 9, 9)))
    }

    @Test
    fun `gabah and batu never make it rice`() {
        assertFalse(QualityMapping.isRice(intArrayOf(0, 0, 0, 50, 50)))
    }
}
