package producer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import interfaces.EventData;

import static java.lang.System.getenv;

public class FraudProducer {
    public static final String RABBITMQ_HOST = getenv().getOrDefault("rabbitHost", "localhost");
    public static final String RABBITMQ_EXCHANGE = getenv().getOrDefault("rabbitExchange", "fraud_exchange");

    Channel channel;

    public FraudProducer() {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(RABBITMQ_HOST);
        try  {
            Connection connection = factory.newConnection();
            this.channel = connection.createChannel();
            channel.exchangeDeclare(RABBITMQ_EXCHANGE, "headers", true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void publishTransactionEvent(EventData transactionEventJson) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();

            String message = objectMapper.writeValueAsString(transactionEventJson);
            channel.basicPublish(RABBITMQ_EXCHANGE, "", null, message.getBytes("UTF-8"));
        } catch (Exception e) {
            System.err.println("Failed to publish transaction event: " + e.getMessage());
        }
    }

}
