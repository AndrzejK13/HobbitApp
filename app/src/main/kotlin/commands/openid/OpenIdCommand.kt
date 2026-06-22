package commands.openid

import components.command.Command
import components.display.DisplayApi

class OpenIdCommand(
    private val displayApi: DisplayApi,
    private val openIdFactory: OpenIdFactory,
    private val packageName: String,
    private val domain: String,
    private val sha1: String,
) : Command {

    override suspend fun execute() {
        displayApi.displayMessage("------------ Client Open ID Generator ------------")
        displayApi.displayMessage("Starts generating id ... ...")

        if (packageName.isEmpty() || domain.isEmpty() || sha1.isEmpty()) {
            error("Information is not complete, some of parameters are empty. Please see `ht help`")
        }
        displayApi.displayMessage("Package Name ... ... $packageName")
        displayApi.displayMessage("App's SHA-1 ... ... $sha1")
        displayApi.displayMessage("App's Domain ... ... $domain")

        val clientOpenIdGenerator = openIdFactory.produceOpenIdGenerator()
        val clientIdAndRedirectURI = clientOpenIdGenerator.generateClientID(
            packageName = packageName,
            appSha1 = sha1,
            appDomain = domain
        )

        if (clientIdAndRedirectURI == null)
            error("Generating client id and redirect Uri failed")

        displayApi.displayMessage("Android OAuth Client ID: " + clientIdAndRedirectURI.first)
        displayApi.displayMessage("Android OAuth Redirect URI: " + clientIdAndRedirectURI.second)
    }
}