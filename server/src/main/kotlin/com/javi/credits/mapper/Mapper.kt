package com.javi.credits.mapper

import com.javi.credits.models.CreditPackage
import com.javi.credits.models.CreditPackageCode
import com.javi.credits.persistence.entities.CreditPackageEntity

internal fun CreditPackage.toEntity() = CreditPackageEntity(
    id = null,
    code = code.value,
    credits = credits,
    priceAmount = priceAmount,
    active = active
)

internal fun CreditPackageEntity.toDomain() = CreditPackage(
    code = CreditPackageCode(code),
    credits = credits,
    priceAmount = priceAmount,
    active = active
)