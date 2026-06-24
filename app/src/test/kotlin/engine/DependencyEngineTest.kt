package engine

import components.Component
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class DependencyEngineTest {

    private val component1 = mockk<Component>(relaxed = true)
    private val component2 = mockk<Component>(relaxed = true)
    private val component3 = mockk<Component>(relaxed = true)

    @Test
    fun testRunDependencies() {
        val dependencyEngine = DependencyEngine(listOf(component1, component2, component3))
        dependencyEngine.run()
        verify { component1.onStart() }
        verify { component2.onStart() }
        verify { component3.onStart() }
    }

    @Test
    fun testClearDependencies() {
        val dependencyEngine = DependencyEngine(listOf(component1, component2, component3))
        dependencyEngine.clear()
        verify { component1.onStop() }
        verify { component2.onStop() }
        verify { component3.onStop() }
    }
}