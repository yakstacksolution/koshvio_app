package com.np.koshvio.core.presentation

import com.np.koshvio.core.domain.DataError

/**
 * Maps typed [DataError]s to user-facing strings. In a localized app, replace these literals
 * with Compose `stringResource` keys — the mapping point stays the same.
 */
fun DataError.toUiMessage(): String = when (this) {
    DataError.Remote.REQUEST_TIMEOUT -> "The request timed out. Please try again."
    DataError.Remote.TOO_MANY_REQUESTS -> "Too many requests. Slow down a moment."
    DataError.Remote.NO_INTERNET -> "No internet connection."
    DataError.Remote.SERVER -> "Something went wrong on the server."
    DataError.Remote.SERIALIZATION -> "We couldn't read the server response."
    DataError.Remote.UNKNOWN -> "An unknown error occurred."
    DataError.Local.DISK_FULL -> "Your device storage is full."
    DataError.Local.NOT_FOUND -> "The requested item was not found."
    DataError.Local.UNKNOWN -> "An unknown error occurred."
}
