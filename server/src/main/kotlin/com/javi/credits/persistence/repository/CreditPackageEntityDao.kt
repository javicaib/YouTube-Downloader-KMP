package com.javi.credits.persistence.repository

import com.javi.credits.persistence.entities.CreditPackageEntity
import org.springframework.data.repository.kotlin.CoroutineCrudRepository
import java.util.*

interface CreditPackageEntityDao : CoroutineCrudRepository<CreditPackageEntity, UUID> {
    suspend fun findByCode(code: String): CreditPackageEntity?

    suspend fun existsByCode(code: String): Boolean
}