import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

    @Autowired
    private final KafkaTemplate kafkaTemplate;

    public void publish(SocketEvent event){
            kafkaTemplate.send("stock-price-topic",event.getSymbole(),event);

            System.out.println("Published: "+ event);
    }

}
