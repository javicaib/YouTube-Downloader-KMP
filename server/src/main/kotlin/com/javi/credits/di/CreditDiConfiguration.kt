package com.javi.credits.di

import com.javi.credits.repository.CreditPackageRepository
import com.javi.credits.use_cases.CreateCreditPackageUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class CreditDiConfiguration {
    @Bean
    fun createCreditPackageUseCase(repository: CreditPackageRepository) =
        CreateCreditPackageUseCase(repository)
}