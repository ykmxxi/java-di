package exchangerate.my;

import java.util.Properties;

public class ExchangeRateSupportFactory {

    private Properties properties;

    private ExchangeRateProvider exchangeRateProvider;
    private ExchangeRateRenderer exchangeRateRenderer;
    public static ExchangeRateSupportFactory getInstance() {
        return new ExchangeRateSupportFactory();
    }

    private ExchangeRateSupportFactory() {
        this.properties = new Properties();
        try {
            // resource 디렉터리에서 exchange-rate.properties 파일을 InputStream으로 가져온다
            final var resourceStream = this.getClass().getClassLoader().getResourceAsStream("exchange-rate.properties");
            properties.load(resourceStream); // 불러온 파일을 properties 객체에 저장

            final var providerClass = properties.getProperty("provider.class");
            final var rendererClass = properties.getProperty("renderer.class");

            // 클래스 이름으로 ExchangeRateProvider와 ExchangeRateRenderer 객체 생성
            this.exchangeRateProvider = (ExchangeRateProvider)Class.forName(providerClass)
                .getDeclaredConstructor()
                .newInstance();
            this.exchangeRateRenderer = (ExchangeRateRenderer)Class.forName(rendererClass)
                .getDeclaredConstructor()
                .newInstance();
            exchangeRateRenderer.setExchangeRateProvider(exchangeRateProvider);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ExchangeRateProvider getExchangeRateProvider() {
        return exchangeRateProvider;
    }

    public ExchangeRateRenderer getExchangeRateRenderer() {
        return exchangeRateRenderer;
    }
}
