package com.jbsoft.scratchcard.worker

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.Data
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import com.jbsoft.scratchcard.domain.usecase.ActivateUseCase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.io.IOException
import java.util.concurrent.TimeUnit

class ActivateWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params), KoinComponent {

    private val activateUseCase: ActivateUseCase by inject()

    override suspend fun doWork(): Result {
        val code = inputData.getString(KEY_CODE) ?: return Result.failure()
        return try {
            val result = activateUseCase(code)
            if (result.isSuccess) {
                val version = result.getOrThrow()
                val output = Data.Builder().putInt(KEY_VERSION, version).build()
                Result.success(output)
            } else {
                val error = result.exceptionOrNull()?.message ?: "Activation failed"
                val output = Data.Builder().putString(KEY_ERROR, error).build()
                Result.failure(output)
            }
        } catch (e: IOException) {
            Result.retry()
        } catch (e: Exception) {
            val output = Data.Builder().putString(KEY_ERROR, e.message ?: "Unknown error").build()
            Result.failure(output)
        }
    }

    companion object {
        const val KEY_CODE = "activation_code"
        const val KEY_VERSION = "activation_version"
        const val KEY_ERROR = "activation_error"

        fun create(code: String): OneTimeWorkRequest {
            val inputData = Data.Builder().putString(KEY_CODE, code).build()
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()
            return OneTimeWorkRequestBuilder<ActivateWorker>()
                .setInputData(inputData)
                .setConstraints(constraints)
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    10_000L,
                    TimeUnit.MILLISECONDS
                )
                .build()
        }
    }
}
