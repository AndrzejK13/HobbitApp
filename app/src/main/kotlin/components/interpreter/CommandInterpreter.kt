package components.interpreter

import components.command.Command

interface CommandInterpreter {

    suspend fun interpret(tokens: List<String>): Command?
}