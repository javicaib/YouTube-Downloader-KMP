package com.javi.credits.repository

import com.javi.credits.models.CreditPackage
import com.javi.credits.models.CreditPackageCode

interface CreditPackageRepository {
    suspend fun createCreditPackage(creditPackage: CreditPackage)
    suspend fun findCreditPackageByCode(code: CreditPackageCode): CreditPackage?
    suspend fun existsCreditPackageByCode(code: CreditPackageCode): Boolean
}