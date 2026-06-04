package com.banyumas.tourism.utils

import android.util.Log

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()

    fun getOrNull(): T? = (this as? Success)?.data

    fun exceptionOrNull(): Exception? = (this as? Error)?.exception

    fun isSuccess(): Boolean = this is Success

    fun isError(): Boolean = this is Error

    fun isLoading(): Boolean = this is Loading
}

// Custom Exceptions
sealed class AppException(message: String = "", cause: Throwable? = null) :
    Exception(message, cause) {

    class NetworkException(message: String = "Network error") :
        AppException(message)

    class ValidationException(message: String = "Validation error") :
        AppException(message)

    class AuthenticationException(message: String = "Authentication failed") :
        AppException(message)

    class DataException(message: String = "Data error") :
        AppException(message)

    class UnknownException(message: String = "Unknown error occurred") :
        AppException(message)

    class NotFound(message: String = "Resource not found") :
        AppException(message)

    class ServerException(message: String = "Server error") :
        AppException(message)
}

// Logger utility
object Logger {
    private const val TAG = "BanyumasTourism"
    private var isDebug = true

    fun setDebug(debug: Boolean) {
        isDebug = debug
    }

    fun d(message: String, throwable: Throwable? = null) {
        if (isDebug) {
            Log.d(TAG, message, throwable)
        }
    }

    fun i(message: String, throwable: Throwable? = null) {
        if (isDebug) {
            Log.i(TAG, message, throwable)
        }
    }

    fun w(message: String, throwable: Throwable? = null) {
        if (isDebug) {
            Log.w(TAG, message, throwable)
        }
    }

    fun e(message: String, throwable: Throwable? = null) {
        if (isDebug) {
            Log.e(TAG, message, throwable)
        }
    }

    fun v(message: String, throwable: Throwable? = null) {
        if (isDebug) {
            Log.v(TAG, message, throwable)
        }
    }
}

// Safe try-catch wrapper
inline fun <T> trySafe(block: () -> T, onError: (Exception) -> T): T {
    return try {
        block()
    } catch (e: Exception) {
        Logger.e("Error: ${e.message}", e)
        onError(e)
    }
}

// Safe coroutine error handler
suspend inline fun <T> safeSuspend(crossinline block: suspend () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: Exception) {
        Logger.e("Suspend error: ${e.message}", e)
        Result.Error(e)
    }
}
