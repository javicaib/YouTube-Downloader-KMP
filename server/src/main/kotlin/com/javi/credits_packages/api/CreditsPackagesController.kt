package com.javi.credits_packages.api

import com.javi.credits_packages.api.dto.CreateCreditPackageDto
import com.javi.credits_packages.api.dto.UpdateCreditPackageRequest
import com.javi.credits_packages.exceptions.CreditPackageAlreadyExistsException
import com.javi.credits_packages.exceptions.CreditPackageNotExistsException
import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.use_cases.*
import kotlinx.coroutines.flow.Flow
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.*
import kotlin.apply

@RestController
@RequestMapping("/api/credits-packages")
class CreditsPackagesController(
    private val createCreditPackageUseCase: CreateCreditPackageUseCase,
    private val getCreditPackageByCodeUseCase: GetCreditPackageByCodeUseCase,
    private val getAllCreditPackagesUseCase: GetAllCreditPackagesUseCase,
    private val updateCreditPackageUseCase: UpdateCreditPackageUseCase,
    private val deleteCreditPackageUseCase: DeleteCreditPackageUseCase
) {

    @GetMapping
    fun getAllCreditPackages(): Flow<CreditPackage> {
        return getAllCreditPackagesUseCase()
    }

    @GetMapping("/{code}")
    suspend fun getCreditPackageByCode(@PathVariable code: String): CreditPackage {
        return getCreditPackageByCodeUseCase(CreditPackageCode(code))
    }

    @PatchMapping("/{code}")
    suspend fun updateCreditPackage(@PathVariable code: String, @RequestBody dto: UpdateCreditPackageRequest) {
        updateCreditPackageUseCase(
            CreditPackage(
                code = CreditPackageCode(code),
                credits = dto.credits,
                priceAmount = dto.priceAmount,
                active = dto.active
            )
        )
    }

    @DeleteMapping("/{code}")
    suspend fun deleteCreditPackage(@PathVariable code: String) {
        deleteCreditPackageUseCase(CreditPackageCode(code))
    }

    @PostMapping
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

    @ExceptionHandler(CreditPackageNotExistsException::class)
    fun handleNotFoundException(ex: CreditPackageNotExistsException) =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            ex.message ?: "Credit package not found."
        ).apply {
            title = "Credit package not found"
        }

    @ExceptionHandler(CreditPackageAlreadyExistsException::class)
    fun handleAlreadyExistsException(ex: CreditPackageAlreadyExistsException) =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.CONFLICT,
            ex.message ?: "A credit package with this code already exists."
        ).apply {
            title = "Credit package already exists"
        }
}