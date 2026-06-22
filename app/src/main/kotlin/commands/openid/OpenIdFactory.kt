package commands.openid

interface OpenIdFactory {
    fun produceOpenIdGenerator(): ClientOpenIdGenerator
}