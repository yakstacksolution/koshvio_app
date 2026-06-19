package com.np.koshvio.core.domain

/**
 * Typed errors produced by the data layer. Splitting [Remote] and [Local] keeps the
 * presentation layer able to map each case to a meaningful, localized message.
 */
sealed interface DataError : AppError {
    enum class Remote : DataError {
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        SERVER,
        SERIALIZATION,
        UNKNOWN,
    }

    enum class Local : DataError {
        DISK_FULL,
        NOT_FOUND,
        UNKNOWN,
    }
}
