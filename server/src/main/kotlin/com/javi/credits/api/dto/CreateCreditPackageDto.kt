package com.javi.credits.api.dto

data class CreateCreditPackageDto(
    val code: String,
    val credits: Int,
    val priceAmount: Int
) {
}