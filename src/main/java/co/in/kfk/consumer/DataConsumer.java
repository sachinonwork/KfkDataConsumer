package co.in.kfk.consumer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DataConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(DataConsumer.class);
    @KafkaListener(topics = "customer_messages", groupId = "test-consumer-group")
    public void dataComesHere(CustomMessage message) {

        LOG.info("Message for connection:{} and location:{}", message.getConnectDetails(), message.getLocation());

    }



}
