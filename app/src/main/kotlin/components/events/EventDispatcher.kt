package components.events

interface EventDispatcher {
    suspend fun dispatch(event: Event)
}