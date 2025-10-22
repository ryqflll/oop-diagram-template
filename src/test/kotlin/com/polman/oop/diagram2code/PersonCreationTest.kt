package com.polman.oop.diagram2code

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PersonCreationTest {

    @Test
    fun `Person dengan name kosong - error`() {
        val ex = assertThrows<IllegalArgumentException> {
            object : Person("X001", "") {
                override fun showInfo() = "dummy"
                override fun calculateFee(daysLate: Int) = 0.0
            }
        }
        assertTrue(ex.message!!.contains("name", true))
    }

    @Test
    fun `Person dengan id kosong - error`() {
        val ex = assertThrows<IllegalArgumentException> {
            object : Person("", "Udin") {
                override fun showInfo() = "dummy"
                override fun calculateFee(daysLate: Int) = 0.0
            }
        }
        assertTrue(ex.message!!.contains("id", true))
    }

    @Test
    fun `nama di-set harus trim`() {
        val m = Member("M001", " Ani ", MemberLevel.REGULAR)
        assertEquals("Ani", m.name)
        m.name = "   Budi   "
        assertEquals("Budi", m.name)
    }

    @Test
    fun `Librarian dengan staffCode kosong - error`() {
        val ex = assertThrows<IllegalArgumentException> {
            Librarian("L02", "Dina", "")
        }
        assertTrue(ex.message!!.contains("staffCode", true))
    }
}
