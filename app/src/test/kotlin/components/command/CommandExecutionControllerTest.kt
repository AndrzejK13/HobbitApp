package components.command

import components.events.EventDispatcher
import components.interpreter.CommandInterpreter
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CommandExecutionControllerTest {

    private val commandInterpreter = mockk<CommandInterpreter>(relaxed = true)
    private val eventDispatcher = mockk<EventDispatcher>(relaxed = true)

//    @Test
//    fun testOnStart_dispatchAppStartedEvent() = runTest {
//        val dispatcher = StandardTestDispatcher(testScheduler)
//        val backgroundScope = TestScope(dispatcher)
//
//        val controller = CommandExecutionController(
//            commandInterpreter = commandInterpreter,
//            eventDispatcher = eventDispatcher,
//            backgroundScope = backgroundScope,
//            dispatcher = dispatcher
//        )
//
//        controller.onStart()
//        advanceUntilIdle()
//
//        coVerify { eventDispatcher.dispatch(Event.AppStarted) }
//    }

    @Test
    fun testOnStop_cancelControllerScope() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val backgroundScope = TestScope(dispatcher)

        val controller = CommandExecutionController(
            commandInterpreter = commandInterpreter,
            eventDispatcher = eventDispatcher,
            backgroundScope = backgroundScope,
            dispatcher = dispatcher
        )

        controller.onStart()
        controller.onStop()

        advanceUntilIdle()
    }
}