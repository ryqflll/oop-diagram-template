package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    // Simpan stok tersedia saat ini (private), inisialisasi = totalCount
    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        require(title.isNotBlank()) { "title tidak boleh kosong" }
        require(author.isNotBlank()) { "author tidak boleh kosong" }
        require(year in 1400..2100) { "year harus dalam rentang 1400..2100" }
        require(totalCount >= 0) { "totalCount harus >= 0" }
        availableCount = totalCount
        checkInvariant()
    }

    private fun checkInvariant() {
        require(availableCount in 0..totalCount) { "Invariant gagal: 0 <= availableCount <= totalCount" }
    }

    fun inStock(): Boolean = availableCount > 0

    override fun loan(to: Member): Boolean {
        // jika stok ada, kurangi dan return true; jika tidak, return false
        if (!inStock()) {
            return false
        }

        if (availableCount <= 0) return false
        availableCount -= 1
        if (availableCount < 0) availableCount = 0 // defensif
        checkInvariant()
        return true
    }

    fun returnOne() {
        // jika sudah penuh, lempar exception
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Tidak bisa return: semua eksemplar sudah tersedia / penuh")
        }
        availableCount += 1
        if (availableCount > totalCount) availableCount = totalCount // defensif
        checkInvariant()
    }

    fun available(): Int = availableCount

    fun info(): String {
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=${availableCount}/$totalCount]"
    }
}