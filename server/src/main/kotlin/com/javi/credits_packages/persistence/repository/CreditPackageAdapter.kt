package com.javi.credits_packages.persistence.repository

import com.javi.credits_packages.mapper.toDomain
import com.javi.credits_packages.mapper.toEntity
import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.repository.CreditPackageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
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

    override fun getAllCreditPackages(): Flow<CreditPackage> {
        return dao.findAll().map { it.toDomain() }
    }

    override suspend fun updateCreditPackage(creditPackage: CreditPackage) {
        dao.save(creditPackage.toEntity())
    }

    override suspend fun deleteCreditPackage(creditPackage: CreditPackage) {
        dao.delete(creditPackage.toEntity())
    }
}