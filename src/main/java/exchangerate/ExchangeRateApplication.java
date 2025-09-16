package exchangerate;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import exchangerate.my.ExchangeRateConfiguration;
import exchangerate.my.ExchangeRateRenderer;

public class ExchangeRateApplication {

    public static void main(String[] args) {
        // final ApplicationContext context = new ClassPathXmlApplicationContext("exchange-rate-context.xml");
        final ApplicationContext context = new AnnotationConfigApplicationContext(ExchangeRateConfiguration.class);
        final ExchangeRateRenderer renderer = context.getBean("exchangeRateRenderer", ExchangeRateRenderer.class);
        renderer.render();
    }
}
