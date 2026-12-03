package com.javi.credits_packages.repository

import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.models.CreditPackageCode
import kotlinx.coroutines.flow.Flow

interface CreditPackageRepository {
    suspend fun createCreditPackage(creditPackage: CreditPackage)
    suspend fun findCreditPackageByCode(code: CreditPackageCode): CreditPackage?
    suspend fun existsCreditPackageByCode(code: CreditPackageCode): Boolean

    fun getAllCreditPackages(): Flow<CreditPackage>

    suspend fun updateCreditPackage(creditPackage: CreditPackage)

    suspend fun deleteCreditPackage(creditPackage: CreditPackage)
}