package engine

import components.Component

class DependencyEngine(private val components: List<Component>) {

    fun run() {
        components.forEach {
            it.onStart()
        }
    }

    fun clear() {
        components.forEach {
            it.onStop()
        }
    }
}