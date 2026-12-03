package com.javi.credits_packages.di

import com.javi.credits_packages.repository.CreditPackageRepository
import com.javi.credits_packages.use_cases.*
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class CreditDiConfiguration {
    @Bean
    fun createCreditPackageUseCase(repository: CreditPackageRepository) =
        CreateCreditPackageUseCase(repository)

    @Bean
    fun getCreditPackageByCodeUseCase(repository: CreditPackageRepository) =
        GetCreditPackageByCodeUseCase(repository)

    @Bean
    fun getAllCreditPackagesUseCase(repository: CreditPackageRepository) =
        GetAllCreditPackagesUseCase(repository)

    @Bean
    fun updateCreditPackageUseCase(repository: CreditPackageRepository) =
        UpdateCreditPackageUseCase(repository)

    @Bean
    fun deleteCreditPackageUseCase(repository: CreditPackageRepository) =
        DeleteCreditPackageUseCase(repository)
}