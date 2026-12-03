package com.javi.credits_packages.api.dto

data class UpdateCreditPackageRequest(
    val credits: Int,
    val priceAmount: Int,
    val active: Boolean
) {
}