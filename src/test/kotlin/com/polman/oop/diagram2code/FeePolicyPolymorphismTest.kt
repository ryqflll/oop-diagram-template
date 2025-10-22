package com.polman.oop.diagram2code

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FeePolicyPolymorphismTest {

    @Test
    fun `Member fee berbeda sesuai level`() {
        val regular = Member("M01", "Rina", MemberLevel.REGULAR)
        val gold = Member("M02", "Tono", MemberLevel.GOLD)
        val platinum = Member("M03", "Sari", MemberLevel.PLATINUM)

        assertEquals(6000.0, regular.calculateFee(3))
        assertEquals(3000.0, gold.calculateFee(2))
        assertEquals(5000.0, platinum.calculateFee(5))
    }

    @Test
    fun `Librarian tidak pernah kena denda`() {
        val lib = Librarian("L01", "Ayu", "STF-123")
        assertEquals(0.0, lib.calculateFee(10))
        assertEquals(0.0, lib.calculateFee(0))
    }

    @Test
    fun `daysLate negatif - error`() {
        val m = Member("M03", "Sari", MemberLevel.PLATINUM)
        val ex = assertThrows<IllegalArgumentException> {
            m.calculateFee(-1)
        }
        assertTrue(ex.message!!.contains("daysLate", true))
    }
}
