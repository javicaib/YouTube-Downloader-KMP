package com.javi.credits.persistence.repository

import com.javi.credits.mapper.toDomain
import com.javi.credits.mapper.toEntity
import com.javi.credits.models.CreditPackage
import com.javi.credits.models.CreditPackageCode
import com.javi.credits.repository.CreditPackageRepository
import org.springframework.stereotype.Repository

@Repository
class CreditPackageAdapter(private val dao: CreditPackageEntityDao) : CreditPackageRepository {
    override suspend fun createCreditPackage(creditPackage: CreditPackage) {
        dao.save(creditPackage.toEntity())
    }

    override suspend fun findCreditPackageByCode(code: CreditPackageCode): CreditPackage? {
        return dao.findByCode(code.value)?.toDomain()
    }

    override suspend fun existsCreditPackageByCode(code: CreditPackageCode): Boolean {
        return dao.existsByCode(code.value)
    }
}