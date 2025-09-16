package exchangerate.my;

// 환율 출력자
public interface ExchangeRateRenderer {
    void render();

    void setExchangeRateProvider(ExchangeRateProvider provider);

    ExchangeRateProvider getExchangeRateProvider();
}
