package com.polman.oop.diagram2code




class Member(
    id: String,
    name: String,
    val level: MemberLevel
) : Person(id, name) {

    override fun showInfo(): String {
        return "Member[id=$id, name=${this.name}, level=$level]"
    }

    override fun calculateFee(daysLate: Int): Double {
        require(daysLate >= 0) { "daysLate harus >= 0" }
        if (daysLate <= 0) return 0.0
        val rate = when (level) {
            MemberLevel.REGULAR -> 2000.0
            MemberLevel.GOLD -> 1500.0
            MemberLevel.PLATINUM -> 1000.0
        }
        val fee = rate * daysLate
        require(fee >= 0.0)
        return fee
    }
}