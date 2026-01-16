package com.example.hse

import com.example.hse.ui.screens.Audit
import org.junit.Assert.assertEquals
import org.junit.Test

class AuditTest {
    @Test
    fun audit_initialization_isCorrect() {
        val audit = Audit("1", "Test Audit", 0.5f, "Pending", "Inspector", "2023-01-01")
        assertEquals("Test Audit", audit.title)
        assertEquals(0.5f, audit.progress)
        assertEquals("Pending", audit.status)
    }
}
