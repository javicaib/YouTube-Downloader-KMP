package com.javi.credits_packages.persistence.repository

import com.javi.credits_packages.persistence.entities.CreditPackageEntity
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import java.util.*

interface CreditPackageEntityDao : CoroutineCrudRepository<CreditPackageEntity, UUID> {
    suspend fun findByCode(code: String): CreditPackageEntity?

    suspend fun existsByCode(code: String): Boolean
}