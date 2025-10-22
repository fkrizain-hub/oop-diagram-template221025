package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.ass

class PersonCreationTest {

    @Test
    fun `membuat Member valid - showInfo menampilkan level dan id`() {
        // Studi Kasus 1: Tes pembuatan objek turunan (Member) yang valid
        val m = Member(id = "M001", name = "Ani", level = MemberLevel.REGULAR)

        assertEquals("Ani", m.name)

        val info = m.showInfo()
        assertTrue(info.contains("Member"), "showInfo harus memuat kata 'Member'")
        assertTrue(info.contains("M001"), "showInfo harus memuat id")
        assertTrue(info.contains("REGULAR"), "showInfo harus memuat level")
    }

    @Test
    fun `membuat Librarian valid - staffCode nonblank dan fee selalu nol`() {
        // Studi Kasus 1: Tes pembuatan objek turunan (Librarian) yang valid
        val l = Librarian(id = "L001", name = "Sari", staffCode = "LIB-777")

        assertEquals("Sari", l.name)

        // Tes ini memvalidasi 'calculateFee' dari implementasi 'Librarian'
        assertEquals(0.0, l.calculateFee(10), 0.00001)

        // Tes ini memvalidasi 'showInfo' dari implementasi 'Librarian'
        val info = l.showInfo()
        assertTrue(info.contains("Librarian"))
        assertTrue(info.contains("LIB-777"))
    }

    @Test
    fun `setter name melakukan trim dan validasi panjang`() {
        // Studi Kasus 1: Tes validasi 'setter' dari class Person
        val m = Member("M002", "Budi", MemberLevel.PLATINUM)

        // 1. Menguji fungsi trim()
        m.name = "  Budi Santoso  "
        assertEquals("Budi Santoso", m.name)

        // 2. Menguji validasi panjang 'n.trim().length in 2..100'
        val exShort = assertThrows<IllegalArgumentException>("Setter harus gagal jika nama < 2 huruf") {
            m.name = "A"
        }
        assertTrue(exShort.message?.contains("name") == true)
    }

    @Test
    fun `gagal membuat turunan Person dengan name blank`() {
        // Studi Kasus 1: Tes validasi 'init' dari class Person (via Member)
        // Menguji 'require(n.isNotBlank())'
        val ex = assertThrows<IllegalArgumentException>("Konstruktor harus gagal jika nama blank") {
            Member(id = "M003", name = "   ", level = MemberLevel.GOLD) // Nama hanya spasi
        }
        assertTrue(ex.message?.contains("name") == true)
    }

    @Test
    fun `gagal membuat turunan Person dengan id blank`() {
        // Studi Kasus 1: Tes validasi 'init' dari class Person (via Librarian)
        // Menguji 'require(id.isNotBlank())'
        val ex = assertThrows<IllegalArgumentException>("Konstruktor harus gagal jika id blank") {
            Librarian(id = "", name = "Dedi", staffCode = "SC-01") // ID kosong
        }
        assertTrue(ex.message?.contains("id") == true)
    }
}