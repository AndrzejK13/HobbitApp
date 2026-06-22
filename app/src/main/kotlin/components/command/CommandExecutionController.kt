package components.command

import components.Component
import components.events.Event
import components.events.EventDispatcher
import components.interpreter.CommandInterpreter
import kotlinx.coroutines.*

class CommandExecutionController(
    private val commandInterpreter: CommandInterpreter,
    private val eventDispatcher: EventDispatcher,
    private val backgroundScope: CoroutineScope,
    dispatcher: CoroutineDispatcher = Dispatchers.IO
) : Component {

    private val coroutineScope = CoroutineScope(SupervisorJob() + dispatcher)

    override fun onStart() {
        backgroundScope.launch { eventDispatcher.dispatch(Event.AppStarted) }

        coroutineScope.launch {
            while (isActive) {
                val input = readln()
                try {
                    val command = commandInterpreter.interpret(
                        input.split(" ")
                            .filter { it.isNotEmpty() }
                    )
                    if (command == null) {
                        backgroundScope.launch { eventDispatcher.dispatch(Event.AppClosed) }
                        break
                    }
                    command.execute()
                } catch (e: IllegalStateException) {
                    backgroundScope.launch { eventDispatcher.dispatch(Event.AppError(msg = e.message ?: "")) }
                }
            }
        }
    }

    override fun onStop() {
        coroutineScope.coroutineContext.cancelChildren()
    }
}