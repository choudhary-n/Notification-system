import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SocketScheduler {

     private final StockProducer producer;

    @Scheduled(fixedRate = 3000)
    public void generateStockPrice() {

        StockEvent event = new StockEvent(
                "AAPL",
                100 + Math.random() * 100,
                (long) (Math.random() * 10000),
                LocalDateTime.now()
        );

        producer.publish(event);
    }

}
