package components.command

interface Command {
    suspend fun execute()
}