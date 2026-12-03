package com.javi.credits_packages.use_cases

import com.javi.credits_packages.repository.CreditPackageRepository

class GetAllCreditPackagesUseCase(private val creditPackageRepository: CreditPackageRepository) {
     operator fun invoke() = creditPackageRepository.getAllCreditPackages()
}