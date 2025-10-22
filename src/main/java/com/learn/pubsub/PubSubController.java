package com.learn.pubsub;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/v1/pubsub")
public class PubSubController {
    private final PubSubService pubSubService;
    private final List<String> receivedMessages = new CopyOnWriteArrayList<>();

    public PubSubController(PubSubService pubSubService) {
        this.pubSubService = pubSubService;

        pubSubService.subscribe("test-topic", (topic, message) -> {
            receivedMessages.add("[" + topic + "] " + message);
        });
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishMessage(
            @RequestParam String topic,
            @RequestParam String message
    ) {
        pubSubService.publish(topic, message);
        return ResponseEntity.ok("Message published to topic: " + topic);
    }

    @GetMapping("/messages")
    public ResponseEntity<List<String>> getMessages() {
        return ResponseEntity.ok(receivedMessages);
    }
}
