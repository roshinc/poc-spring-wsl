package com.example.poc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private static final Logger logger = LoggerFactory.getLogger(HelloController.class);

    private final AtomicLong requestCounter = new AtomicLong();

    @GetMapping("/hello")
    public String hello() {
        long count = requestCounter.incrementAndGet();
        logger.info("Received request to /hello endpoint (request #{})", count);
        logger.debug("Generating greeting at {}", LocalDateTime.now());
        return "Hello from Liberty + Spring Boot";
    }

    @GetMapping("/hello/{name}")
    public Map<String, String> helloName(@PathVariable String name) {
        long count = requestCounter.incrementAndGet();
        logger.info("Received personalized hello request for '{}' (request #{})", name, count);

        if (name.isBlank()) {
            logger.warn("Received blank name parameter");
            return Map.of("greeting", "Hello, stranger!");
        }

        logger.debug("Building greeting response for '{}'", name);
        return Map.of("greeting", "Hello, " + name + "!", "timestamp", LocalDateTime.now().toString());
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        logger.info("Health status check requested");
        long totalRequests = requestCounter.get();
        logger.debug("Total requests served so far: {}", totalRequests);

        Map<String, Object> status = Map.of(
                "status", "UP",
                "totalRequests", totalRequests,
                "timestamp", LocalDateTime.now().toString(),
                "javaVersion", System.getProperty("java.version")
        );

        logger.trace("Full status response: {}", status);
        return status;
    }

    @PostMapping("/echo")
    public Map<String, Object> echo(@RequestBody String body) {
        logger.info("Echo endpoint called with body length: {}", body.length());
        logger.debug("Echo body content: {}", body);
        return Map.of("echo", body, "receivedAt", LocalDateTime.now().toString());
    }

    @GetMapping("/compute")
    public Map<String, Object> compute(@RequestParam(defaultValue = "10") int n) {
        logger.info("Compute endpoint called with n={}", n);

        if (n < 0) {
            logger.error("Invalid input: n={} is negative", n);
            return Map.of("error", "n must be non-negative");
        }
        if (n > 40) {
            logger.warn("Large input detected: n={}, this may be slow", n);
        }

        long start = System.nanoTime();
        long result = fibonacci(n);
        long durationMs = (System.nanoTime() - start) / 1_000_000;

        logger.info("Computed fibonacci({}) = {} in {} ms", n, result, durationMs);
        logger.debug("Computation details - input: {}, result: {}, duration: {} ms", n, result, durationMs);

        return Map.of("input", n, "fibonacci", result, "computeTimeMs", durationMs);
    }

    @GetMapping("/items")
    public List<Map<String, String>> listItems() {
        logger.info("Listing sample items");
        List<Map<String, String>> items = List.of(
                Map.of("id", "1", "name", "Widget"),
                Map.of("id", "2", "name", "Gadget"),
                Map.of("id", "3", "name", "Doohickey")
        );
        logger.debug("Returning {} items", items.size());
        return items;
    }

    private long fibonacci(int n) {
        logger.trace("Computing fibonacci({})", n);
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }
}
