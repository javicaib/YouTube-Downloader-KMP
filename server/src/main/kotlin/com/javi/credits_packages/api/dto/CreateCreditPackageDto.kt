package com.javi.credits_packages.api.dto

data class CreateCreditPackageDto(
    val code: String,
    val credits: Int,
    val priceAmount: Int
) {
}