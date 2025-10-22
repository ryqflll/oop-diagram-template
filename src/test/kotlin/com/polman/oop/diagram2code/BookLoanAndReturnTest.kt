package com.polman.oop.diagram2code

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class BookLoanAndReturnTest {

    @Test
    fun `loan dan return flow berjalan benar`() {
        val b = Book("B010", "OOP", "Susetyo", 2020, 2)
        val m = Member("M010", "Rudi", MemberLevel.REGULAR)

        assertTrue(b.loan(m))
        assertEquals(1, b.available())
        assertTrue(b.loan(m))
        assertEquals(0, b.available())
        assertFalse(b.loan(m)) // stok habis

        b.returnOne()
        assertEquals(1, b.available())
        b.returnOne()
        assertEquals(2, b.available())
    }

    @Test
    fun `returnOne melebihi stok - error`() {
        val b = Book("B099", "Algo", "Heru", 2019, 1)
        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne()
        }
        assertTrue(ex.message!!.contains("penuh") || ex.message!!.contains("sudah tersedia"))
    }
}
