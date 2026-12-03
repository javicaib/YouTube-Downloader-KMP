package com.javi.credits.api

import com.javi.credits.api.dto.CreateCreditPackageDto
import com.javi.credits.models.CreditPackage
import com.javi.credits.models.CreditPackageCode
import com.javi.credits.use_cases.CreateCreditPackageUseCase
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/credits")
class CreditsPackagesController(private val createCreditPackageUseCase: CreateCreditPackageUseCase) {
    @PostMapping("/create")
    @ResponseStatus(HttpStatus.ACCEPTED)
    suspend fun createCreditPackage(@RequestBody dto: CreateCreditPackageDto) {
        createCreditPackageUseCase(
            creditPackage = CreditPackage(
                code = CreditPackageCode(dto.code),
                credits = dto.credits,
                priceAmount = dto.priceAmount,
                active = true
            )
        )
    }

}