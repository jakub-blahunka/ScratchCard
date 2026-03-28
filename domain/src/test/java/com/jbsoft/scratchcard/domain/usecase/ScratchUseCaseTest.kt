package com.jbsoft.scratchcard.domain.usecase

import com.jbsoft.scratchcard.domain.model.ScratchCardState
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ScratchUseCaseTest {

    private val repository = mockk<ScratchCardRepository>(relaxed = true)
    private val testScope = TestScope()
    private val testDispatcher = StandardTestDispatcher(testScope.testScheduler)
    private lateinit var useCase: ScratchUseCase

    @Before
    fun setUp() {
        useCase = ScratchUseCase(repository, testDispatcher)
    }

    @Test
    fun `invoke should generate code and update repository with SCRATCHED state`() = testScope.runTest {
        // When
        val code = useCase()
        advanceUntilIdle()

        // Then
        assertNotNull(code)
        coVerify { repository.updateScratchCard(any(), ScratchCardState.SCRATCHED) }
    }
}
