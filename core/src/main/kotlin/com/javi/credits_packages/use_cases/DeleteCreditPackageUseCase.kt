package com.javi.credits_packages.use_cases

import com.javi.credits_packages.exceptions.CreditPackageNotExistsException
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.repository.CreditPackageRepository

class DeleteCreditPackageUseCase(private val repository: CreditPackageRepository) {
    suspend operator fun invoke(creditPackageCode: CreditPackageCode) {
        val existingPackage = repository.findCreditPackageByCode(creditPackageCode)
            ?: throw CreditPackageNotExistsException(creditPackageCode)

        repository.deleteCreditPackage(existingPackage)
    }
}