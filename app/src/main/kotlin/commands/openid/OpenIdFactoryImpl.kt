package commands.openid

class OpenIdFactoryImpl : OpenIdFactory {
    override fun produceOpenIdGenerator(): ClientOpenIdGenerator = ClientOpenIdGenerator()
}