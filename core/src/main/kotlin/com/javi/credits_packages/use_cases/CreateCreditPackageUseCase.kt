package com.javi.credits_packages.use_cases

import com.javi.credits_packages.exceptions.CreditPackageAlreadyExistsException
import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.repository.CreditPackageRepository

class CreateCreditPackageUseCase(private val creditPackageRepository: CreditPackageRepository) {
    suspend operator fun invoke(creditPackage: CreditPackage) {

        if (creditPackageRepository.existsCreditPackageByCode(creditPackage.code)) {
            throw CreditPackageAlreadyExistsException(creditPackage.code)
        }
        
        creditPackageRepository.createCreditPackage(creditPackage)
    }
}