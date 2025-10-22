package com.polman.oop.diagram2code

import java.lang.IllegalArgumentException // Pastikan ini di-import

fun main() {
    println("=== TEMPLATE OOP: Lengkapi TODO di kelas-kelas terlebih dahulu ===")

    // --- Studi Kasus 1: Registrasi Peran & Info ---
    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    val m2 = Member("M002", "John", MemberLevel.PLATINUM)
    val lib = Librarian("L001", "Cella", "LIB-777")
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())

    m1.name = "Ani Putri"
    println("Nama m1: '${m1.name}'")

    // --- Studi Kasus 2: Denda Polimorfik ---
    println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
    println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
    println("Fee Librarian (3 hari): ${lib.calculateFee(3)}")

    // --- Studi Kasus 3: Peminjaman Buku ---
    val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
    println(b1.info()) // Stok awal: 2/2

    println("loan(m1) = ${b1.loan(m1)} -> stock = ${b1.available()}") // Stok: 1/2
    println("loan(m2) = ${b1.loan(m2)} -> stock = ${b1.available()}") // Stok: 0/2
    println("loan(m1) (habis) = ${b1.loan(m1)} -> stock = ${b1.available()}") // Stok: 0/2 (gagal pinjam)

    // --- Studi Kasus 4: Pengembalian & Over-Capacity ---

    // 1. Kembalikan buku pertama (stok jadi 1/2)
    b1.returnOne()
    println("setelah returnOne -> stock = ${b1.available()}")

    // 2. Kembalikan buku kedua (stok jadi 2/2)
    b1.returnOne()
    println("setelah returnOne kedua -> stock = ${b1.available()}")

    // 3. INI SIMULASINYA: Coba kembalikan lagi saat stok sudah penuh
    println("\n[Simulasi] Mencoba mengembalikan buku saat stok sudah penuh...")
    try {
        // Panggilan ini akan GAGAL dan melempar Exception
        b1.returnOne()

        // Baris ini TIDAK akan tercetak jika exception terjadi
        println("ERROR: Seharusnya melempar exception, tapi tidak.")

    } catch (e: IllegalArgumentException) { // <-- Jaring yang benar

        // Program akan lompat ke sini, BUKAN crash
        // Inilah "exception informatif" yang diminta
        println("SUKSES: Over-capacity terdeteksi dengan benar.")
        println("Pesan Error: ${e.message}")
    }

    // --- Studi Kasus 5: Laporan Ringkas & Konsistensi ---
    println("\n\n=== LAPORAN RINGKAS ===")
    println("--- PERSONS ---")
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())

    println("--- BOOKS ---")
    // Laporan ini konsisten, b1.info() akan menunjukkan stok akhir (2/2)
    println(b1.info())
}