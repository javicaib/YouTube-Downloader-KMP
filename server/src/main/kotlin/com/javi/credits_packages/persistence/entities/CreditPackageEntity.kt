package com.javi.credits_packages.persistence.entities

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.util.*

@Table("credit_package")
data class CreditPackageEntity(
    @Id
    val id: UUID? = null,
    val code: String,
    val credits: Int,
    val priceAmount: Int,
    val active: Boolean
)