import components.command.CommandExecutionController
import commands.openid.OpenIdFactoryImpl
import components.display.DisplayApi
import components.display.DisplayManager
import components.events.Event
import components.events.EventManager
import components.events.EventObserver
import components.interpreter.CommandInterpreter
import components.interpreter.CommandInterpreterImpl
import engine.DependencyEngine
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart

fun main() = runBlocking {
    AppComponents.eventObserver
        .onEvent
        .onStart {
            AppComponents.dependencyEngine.run()
            AppComponents.displayApi.displayWelcomeScreen()
        }
        .onEach {
            if (it is Event.AppError) {
                AppComponents.displayApi.displayMessage(it.msg)
            }
        }.first { it == Event.AppClosed }

    AppComponents.dependencyEngine.clear()
}

@OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
private object AppComponents {
    private val displayDispatcher = newSingleThreadContext("DisplayThread")
    private val backgroundScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    val displayApi: DisplayApi = DisplayManager(displayDispatcher)

    private val eventManager = EventManager()
    private val commandInterpreter: CommandInterpreter = CommandInterpreterImpl(
        displayApi = displayApi,
        openIdFactory = OpenIdFactoryImpl()
    )

    private val commandExecutionController = CommandExecutionController(
        commandInterpreter = commandInterpreter,
        eventDispatcher = eventManager,
        backgroundScope = backgroundScope,
        dispatcher = Dispatchers.IO
    )

    val dependencyEngine = DependencyEngine(listOf(commandExecutionController))
    val eventObserver: EventObserver = eventManager
}