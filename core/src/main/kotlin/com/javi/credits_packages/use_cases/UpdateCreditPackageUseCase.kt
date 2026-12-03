package com.javi.credits_packages.use_cases

import com.javi.credits_packages.exceptions.CreditPackageNotExistsException
import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.repository.CreditPackageRepository

class UpdateCreditPackageUseCase(private val repository: CreditPackageRepository) {
    suspend operator fun invoke(creditPackage: CreditPackage) {
        val existingPackage = repository.findCreditPackageByCode(creditPackage.code)
            ?: throw CreditPackageNotExistsException(creditPackage.code)

        repository.updateCreditPackage(
            existingPackage.copy(
                credits = creditPackage.credits,
                priceAmount = creditPackage.priceAmount,
                active = creditPackage.active
            )
        )
    }
}