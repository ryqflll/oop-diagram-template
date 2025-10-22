package com.polman.oop.diagram2code


/**
 * abstract class Person
 *
 * Invarian:
 * - id non-blank
 * - name 2 .. 100 chars (trim), validateName() dipanggil di init/setter
 */
abstract class Person(
    val id: String,
    name: String
) {
    var name: String = name
        set(value) {
            validateName(value)
            field = value.trim()
        }

    init {
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        validateName(name)
        // ensure trimmed stored
        this.name = name
    }

    /**
     * Validasi nama:
     * - tidak kosong setelah trim
     * - panjang 2 .. 100
     * Lempar IllegalArgumentException jika tidak valid.
     */
    protected fun validateName(n: String) {
        val t = n.trim()
        require(t.isNotBlank()) { "name tidak boleh kosong" }
        require(t.length in 2..100) { "name harus 2 .. 100 karakter" }
    }

    /** Ringkasan identitas untuk audit/log. */
    abstract fun showInfo(): String

    /**
     * Hitung denda keterlambatan:
     * - Kontrak: daysLate >= 0 + hasil >= 0.0
     * - Implementasi di subclass (polimorfik).
     */
    abstract fun calculateFee(daysLate: Int): Double
}