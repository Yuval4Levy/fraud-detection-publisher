package commands;

import interfaces.BaseCommand;
import interfaces.BaseRequest;
import interfaces.EventData;
import objects.TransactionEvent;
import producer.FraudProducer;

public class PublishTransactionCommand implements BaseCommand {
    private final FraudProducer fraudProducer;

    public PublishTransactionCommand(FraudProducer fraudProducer) {
        this.fraudProducer = fraudProducer;
    }

    @Override
    public void execute(BaseRequest request) {
        try {
            fraudProducer.publishTransactionEvent(request.getEventData());
        } catch (Exception e) {
            System.err.println("Failed to publish transaction event: " + e.getMessage());
        }
    }
}
