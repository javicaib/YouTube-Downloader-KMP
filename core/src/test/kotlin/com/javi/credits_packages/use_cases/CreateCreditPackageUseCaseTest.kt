package com.javi.credits_packages.use_cases

import com.javi.credits_packages.exceptions.CreditPackageAlreadyExistsException
import com.javi.credits_packages.models.CreditPackage
import com.javi.credits_packages.models.CreditPackageCode
import com.javi.credits_packages.repository.CreditPackageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertSame

class CreateCreditPackageUseCaseTest {
    @Test
    fun `creates package after checking its code does not exist`() = runTest {
        val repository = RecordingCreditPackageRepository()
        val useCase = CreateCreditPackageUseCase(repository)
        val creditPackage = sampleCreditPackage()

        useCase(creditPackage)

        assertEquals(listOf(creditPackage.code), repository.queriedCodes)
        assertEquals(listOf(creditPackage), repository.createdPackages)
        assertEquals(listOf("exists", "create"), repository.operations)
    }

    @Test
    fun `throws when a package with the same code already exists`() = runTest {
        val repository = RecordingCreditPackageRepository().apply { existsResult = true }
        val useCase = CreateCreditPackageUseCase(repository)
        val creditPackage = sampleCreditPackage()

        val exception = assertFailsWith<CreditPackageAlreadyExistsException> {
            useCase(creditPackage)
        }

        assertEquals(creditPackage.code, exception.code)
        assertEquals(listOf(creditPackage.code), repository.queriedCodes)
        assertEquals(emptyList(), repository.createdPackages)
        assertEquals(listOf("exists"), repository.operations)
    }

    @Test
    fun `propagates errors while checking for an existing package`() = runTest {
        val expectedException = IllegalStateException("lookup failed")
        val repository = RecordingCreditPackageRepository().apply { existsError = expectedException }
        val useCase = CreateCreditPackageUseCase(repository)

        val actualException = assertFailsWith<IllegalStateException> {
            useCase(sampleCreditPackage())
        }

        assertSame(expectedException, actualException)
        assertEquals(listOf("exists"), repository.operations)
        assertEquals(emptyList(), repository.createdPackages)
    }

    @Test
    fun `propagates errors while creating a package`() = runTest {
        val expectedException = IllegalStateException("create failed")
        val repository = RecordingCreditPackageRepository().apply { createError = expectedException }
        val useCase = CreateCreditPackageUseCase(repository)
        val creditPackage = sampleCreditPackage()

        val actualException = assertFailsWith<IllegalStateException> {
            useCase(creditPackage)
        }

        assertSame(expectedException, actualException)
        assertEquals(listOf(creditPackage.code), repository.queriedCodes)
        assertEquals(listOf(creditPackage), repository.createdPackages)
        assertEquals(listOf("exists", "create"), repository.operations)
    }

    private fun sampleCreditPackage() = CreditPackage(
        code = CreditPackageCode("STARTER"),
        credits = 100,
        priceAmount = 500,
        active = true
    )

    private class RecordingCreditPackageRepository : CreditPackageRepository {
        var existsResult = false
        var existsError: Throwable? = null
        var createError: Throwable? = null

        val operations = mutableListOf<String>()
        val queriedCodes = mutableListOf<CreditPackageCode>()
        val createdPackages = mutableListOf<CreditPackage>()

        override suspend fun createCreditPackage(creditPackage: CreditPackage) {
            operations += "create"
            createdPackages += creditPackage
            createError?.let { throw it }
        }

        override suspend fun findCreditPackageByCode(code: CreditPackageCode): CreditPackage? =
            error("findCreditPackageByCode should not be called")

        override suspend fun existsCreditPackageByCode(code: CreditPackageCode): Boolean {
            operations += "exists"
            queriedCodes += code
            existsError?.let { throw it }
            return existsResult
        }

        override fun getAllCreditPackages(): Flow<CreditPackage> {
            TODO("Not yet implemented")
        }

        override suspend fun updateCreditPackage(creditPackage: CreditPackage) {
            TODO("Not yet implemented")
        }

        override suspend fun deleteCreditPackage(creditPackage: CreditPackage) {
            TODO("Not yet implemented")
        }
    }
}
