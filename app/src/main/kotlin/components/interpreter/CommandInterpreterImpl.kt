package components.interpreter

import components.command.Command
import commands.decryption.DecryptionCommand
import commands.encryption.EncryptionCommand
import commands.help.HelpCommand
import commands.info.SecurityAlgoCommand
import commands.openid.OpenIdCommand
import commands.openid.OpenIdFactory
import commands.info.SecurityProvidersCommand
import commands.keygen.KeyGenCommand
import components.display.DisplayApi
import kotlin.math.min

class CommandInterpreterImpl(
    private val displayApi: DisplayApi,
    private val openIdFactory: OpenIdFactory
) : CommandInterpreter {

    override suspend fun interpret(tokens: List<String>): Command? {
        when {
            tokens.isEmpty() -> error(INCOMPLETE_COMMAND_MSG)
            tokens.first() == H_EXIT_COMMAND -> return null
            tokens.first() != H_BASE -> error(tokens.first() + " " + INVALID_COMMAND_MSG)
            tokens.size < COMMAND_MIN_SIZE -> error(INCOMPLETE_COMMAND_MSG)
        }

        return when (tokens[COMMAND_IDX]) {
            H_OPENID -> prepareOpenIdCommand(tokens)
            H_HELP -> HelpCommand(displayApi)
            H_PROVIDERS -> SecurityProvidersCommand(displayApi)
            H_ALGORITHMS -> SecurityAlgoCommand(
                displayApi = displayApi,
                services = tokens.drop(2)
            )
            H_KEYGEN -> prepareKeyGenCommand(tokens)
            H_ENCRYPT -> prepareEncryptCommand(tokens)
            H_DECRYPT -> prepareDecryptCommand(tokens)
            H_EXIT_COMMAND -> return null
            else -> error("${tokens[COMMAND_IDX]} is not a ht command. Please see `ht help`")
        }
    }

    private fun prepareOpenIdCommand(tokens: List<String>): Command {
        if (tokens.size < COMMAND_OPENID_MIN_SIZE)
            error("Open Id command is invalid please check it out. Please see `ht help`")

        var packageName = ""
        var ssh1 = ""
        var domain = ""

        var cmdPtr = 2
        while (cmdPtr < COMMAND_OPENID_MIN_SIZE) {
            when (tokens[cmdPtr]) {
                H_OPENID_PKG -> packageName = tokens[cmdPtr+1]
                H_OPENID_SSH -> ssh1 = tokens[cmdPtr+1]
                H_OPENID_DOMAIN -> domain = tokens[cmdPtr+1]
                else -> error("${tokens[cmdPtr]} is not a openId command. Please see `ht help`")
            }
            cmdPtr += 2
        }
        return OpenIdCommand(
            displayApi = displayApi,
            openIdFactory = openIdFactory,
            packageName = packageName,
            domain = domain,
            sha1 = ssh1
        )
    }

    private fun prepareKeyGenCommand(tokens: List<String>): Command {
        if (tokens.size != COMMAND_KEYGEN_MAX_SIZE && tokens.size != COMMAND_KEYGEN_MIN_SIZE)
            error("Keygen command is invalid please check it out. Please see `ht help`")

        var algo = ""
        var provider = ""

        var cmdPtr = 2
        while (cmdPtr < min(tokens.size, COMMAND_KEYGEN_MAX_SIZE)) {
            when (tokens[cmdPtr]) {
                H_KEYGEN_ALGO -> algo = tokens[cmdPtr+1]
                H_KEYGEN_PROVIDER -> provider = tokens[cmdPtr+1]
                else -> error("${tokens[cmdPtr]} is not a keygen command. Please see `ht help`")
            }
            cmdPtr += 2
        }

        return KeyGenCommand(
            displayApi = displayApi,
            algorithm = algo,
            provider = provider
        )
    }

    private fun prepareEncryptCommand(tokens: List<String>): Command {
        if (tokens.size != COMMAND_ED_SIZE)
            error("Encrypt command is invalid please check it out. Please see `ht help`")

        var algo = ""
        var publicKey = ""

        var cmdPtr = 2
        while (cmdPtr < COMMAND_ED_SIZE -1) {
            when(tokens[cmdPtr]) {
                H_KEY -> publicKey = tokens[cmdPtr+1]
                H_ALGO -> algo = tokens[cmdPtr+1]
                else -> error("${tokens[cmdPtr]} is not a encrypt command. Please see `ht help`")
            }
            cmdPtr += 2
        }

        if (tokens[cmdPtr].isEmpty())
            error("The text to be encrypted is empty. Please see `ht help`")

        return EncryptionCommand(
            text = tokens[cmdPtr],
            publicKey = publicKey,
            algorithm = algo,
            displayApi = displayApi,
        )
    }

    private fun prepareDecryptCommand(tokens: List<String>): Command {
        if (tokens.size != COMMAND_ED_SIZE)
            error("Decrypt command is invalid please check it out. Please see `ht help`")

        var algo = ""
        var privateKey = ""

        var cmdPtr = 2
        while (cmdPtr < COMMAND_ED_SIZE -1) {
            when(tokens[cmdPtr]) {
                H_KEY -> privateKey = tokens[cmdPtr+1]
                H_ALGO -> algo = tokens[cmdPtr+1]
                else -> error("${tokens[cmdPtr]} is not a decrypt command. Please see `ht help`")
            }
            cmdPtr += 2
        }

        if (tokens[cmdPtr].isEmpty())
            error("The text to be decrypted is empty. Please see `ht help`")

        return DecryptionCommand(
            text = tokens[cmdPtr],
            privateKey = privateKey,
            algorithm = algo,
            displayApi = displayApi,
        )
    }

    private companion object {
        const val COMMAND_IDX = 1
        const val COMMAND_MIN_SIZE = 2
        const val COMMAND_OPENID_MIN_SIZE = 8
        const val COMMAND_KEYGEN_MIN_SIZE = 4
        const val COMMAND_KEYGEN_MAX_SIZE = 6
        const val COMMAND_ED_SIZE = 7

        const val INVALID_COMMAND_MSG = "cannot be recognized as a command"
        const val INCOMPLETE_COMMAND_MSG = "Command is missing. Please see `ht help` for an overview of the system."
    }
}