package requests;

import interfaces.BaseRequest;
import objects.TransactionEvent;

public class PostTransactionEventRequest implements BaseRequest {
    private TransactionEvent event;

    /**
     * Default constructor for JSON deserialization by Spring.
     */
    public PostTransactionEventRequest() {
    }

    public PostTransactionEventRequest(TransactionEvent transactionEvent) {
        this.event = transactionEvent;
    }

    public void setEvent(TransactionEvent event) {
        this.event = event;
    }

    @Override
    public TransactionEvent getEventData() {
        return event;
    }
}
