package com.jbsoft.scratchcard.domain.usecase

import com.jbsoft.scratchcard.domain.dispatcher.TestDispatcherProvider
import com.jbsoft.scratchcard.domain.model.ScratchCardState
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ActivateUseCaseTest {

    private val repository = mockk<ScratchCardRepository>(relaxed = true)
    private val testScope = TestScope()
    private val testDispatcher = StandardTestDispatcher(testScope.testScheduler)
    private lateinit var useCase: ActivateUseCase
    private lateinit var dispatcherProvider: TestDispatcherProvider

    @Before
    fun setUp() {
        dispatcherProvider = TestDispatcherProvider(
            io = testDispatcher,
            main = testDispatcher,
            default = testDispatcher
        )
        useCase = ActivateUseCase(repository, dispatcherProvider.io)
    }

    @Test
    fun `invoke should return success and update repository when version is above threshold`() = testScope.runTest {
        // Given
        val code = "test-code"
        val version = 300000
        coEvery { repository.fetchVersion(code) } returns version

        // When
        val result = useCase(code)

        // Then
        assertTrue(result.isSuccess)
        assertEquals(version, result.getOrNull())
        coVerify { repository.updateScratchCard(code, ScratchCardState.ACTIVATED) }
    }

    @Test
    fun `invoke should return failure and NOT update repository when version is below threshold`() = testScope.runTest {
        // Given
        val code = "test-code"
        val version = 100000
        coEvery { repository.fetchVersion(code) } returns version

        // When
        val result = useCase(code)

        // Then
        assertTrue(result.isFailure)
        coVerify(exactly = 0) { repository.updateScratchCard(any(), any()) }
    }

    @Test
    fun `invoke should return failure when repository throws exception`() = testScope.runTest {
        // Given
        val code = "test-code"
        coEvery { repository.fetchVersion(code) } throws Exception("Network error")

        // When
        val result = useCase(code)

        // Then
        assertTrue(result.isFailure)
        coVerify(exactly = 0) { repository.updateScratchCard(any(), any()) }
    }
}
