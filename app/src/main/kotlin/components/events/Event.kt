package components.events

sealed interface Event {
    data object AppStarted : Event
    data object AppClosed : Event
    data class AppError(val msg: String) : Event
}