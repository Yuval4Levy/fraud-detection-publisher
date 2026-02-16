package api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import commands.PublishTransactionCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import producer.FraudProducer;
import requests.PostTransactionEventRequest;

/**
 * REST Controller for handling fraud detection transaction events.
 *
 * This controller provides an HTTP endpoint to receive transaction events and
 * publish them to a message broker for fraud detection processing.
 */
@RestController
@RequestMapping("/fraud-detection")
public class FraudDetectionController {

    /**
     * Receives a transaction event and publishes it for fraud detection.
     *
     * Accepts POST requests with a JSON payload containing transaction details,
     * validates the request, and publishes the event to RabbitMQ via the
     * PublishTransactionCommand.
     *
     * @param transactionEvent the transaction event request containing transaction details
     * @return ResponseEntity with success message if published successfully,
     *         or error message with 500 status if an exception occurs
     */
    @PostMapping("/post-transaction")
    @JsonIgnoreProperties(ignoreUnknown = true)
    public ResponseEntity<String> publishTransactionEvent(@NonNull @RequestBody PostTransactionEventRequest transactionEvent) {
        ResponseEntity<String> retVal;

        try {
            FraudProducer fraudProducer = new FraudProducer();
            PublishTransactionCommand publishCommand = new PublishTransactionCommand(fraudProducer);

            publishCommand.execute(transactionEvent);

            retVal = ResponseEntity.ok("Transaction event published successfully");
        } catch (Exception e) {
            retVal = ResponseEntity.status(500).body("Failed to publish transaction event: " + e.getMessage());
        }

        return retVal;
    }
}
