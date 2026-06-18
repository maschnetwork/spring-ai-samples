package com.maschnetwork.bedrockchat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);
    private static final int MAX_MESSAGE_LENGTH = 1000;

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody(required = false) ChatRequest request) {
        String message = (request == null || request.message() == null || request.message().isBlank())
                ? "Tell me a joke"
                : request.message();

        if (message.length() > MAX_MESSAGE_LENGTH) {
            return ResponseEntity.badRequest()
                    .body("Message exceeds maximum length of " + MAX_MESSAGE_LENGTH + " characters.");
        }

        try {
            String response = this.chatClient.prompt()
                    .user(message)
                    .call()
                    .content();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error calling Bedrock chat model", e);
            return ResponseEntity.status(503)
                    .body("Bedrock service is currently unavailable. Please check your AWS credentials and try again.");
        }
    }

    public record ChatRequest(String message) {
    }

}
