package com.javi.credits_packages.mapper

import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.persistence.entities.CreditPackageEntity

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