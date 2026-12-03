package com.javi.credits.use_cases

import com.javi.credits.exceptions.CreditPackageAlreadyExistsException
import com.javi.credits.models.CreditPackage
import com.javi.credits.repository.CreditPackageRepository

class CreateCreditPackageUseCase(private val creditPackageRepository: CreditPackageRepository) {
    suspend operator fun invoke(creditPackage: CreditPackage) {

        if (creditPackageRepository.existsCreditPackageByCode(creditPackage.code)) {
            throw CreditPackageAlreadyExistsException(creditPackage.code)
        }
        
        creditPackageRepository.createCreditPackage(creditPackage)
    }
}