package components.events

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

class EventManager : EventObserver, EventDispatcher {

    private val _onEvent = MutableSharedFlow<Event>()
    override val onEvent: SharedFlow<Event> = _onEvent

    override suspend fun dispatch(event: Event) {
        _onEvent.emit(event)
    }
}