package com.javi.credits_packages.models


@JvmInline
value class CreditPackageCode(val value: String) {
    init {
        require(value.matches(Regex("^[A-Z0-9]+(_[A-Z0-9]+)*$"))) {
            "Credit package code must contain only uppercase letters, numbers and underscores."
        }
    }

    override fun toString(): String = value
}

data class CreditPackage(
    val code: CreditPackageCode,
    val credits: Int,
    val priceAmount: Int,
    val active: Boolean
) {
    init {
        require(credits > 0) {
            "Credits must be greater than zero."
        }

        require(priceAmount >= 0) {
            "Price amount must be zero or greater."
        }
    }
}