package com.javi.credits_packages.use_cases

import com.javi.credits_packages.exceptions.CreditPackageNotExistsException
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.repository.CreditPackageRepository

class GetCreditPackageByCodeUseCase(private val creditPackageRepository: CreditPackageRepository) {
    suspend operator fun invoke(code: CreditPackageCode) = creditPackageRepository.findCreditPackageByCode(code) ?: throw CreditPackageNotExistsException(code)
}