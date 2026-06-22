package components.events

import kotlinx.coroutines.flow.SharedFlow

interface EventObserver {
    val onEvent: SharedFlow<Event>
}