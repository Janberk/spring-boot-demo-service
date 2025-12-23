package de.canberk.spring_boot_demo_service.controller;

import de.canberk.spring_boot_demo_service.dto.GreetingResponse;
import de.canberk.spring_boot_demo_service.dto.MultipleGreetingRequest;
import de.canberk.spring_boot_demo_service.mapper.GreetingMapper;
import de.canberk.spring_boot_demo_service.service.GreetingService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller - thin HTTP layer
 * Responsibilities:
 * - Handle HTTP requests/responses
 * - Call service layer
 * - Use mapper to convert Domain → DTO
 * 
 * Notice: No business logic here!
 */
@RestController
@RequestMapping("/api/v1/greetings")
public class HelloWorldController {

    private final GreetingService greetingService;
    private final GreetingMapper greetingMapper;

    @Autowired
    public HelloWorldController(
        GreetingService greetingService,
        GreetingMapper greetingMapper) {
        this.greetingService = greetingService;
        this.greetingMapper = greetingMapper;
    }

    /**
     * GET endpoint - clean flow: Service → Domain → Mapper → DTO
     */
    @GetMapping
    public ResponseEntity<GreetingResponse> getGreeting(
        @RequestParam(required = false) String name) {

        var greeting = greetingService.generateGreeting(name);
        var response = greetingMapper.toResponse(greeting);

        return ResponseEntity.ok(response);
    }

    /**
     * POST endpoint - demonstrates mapping lists
     * Notice: Using method reference for cleaner code
     * Now with @Valid to trigger validation
     */
    @PostMapping
    public ResponseEntity<List<GreetingResponse>> getMultipleGreetings(
        @Valid @RequestBody MultipleGreetingRequest request) {

        // var greetings = greetingService.generateMultipleGreetings(request.names());

        var customGreetings = greetingService
            .generateCustomGreetings(request.names(), "Good morning, %s!");

        // Map domain list to DTO list using method reference
        var responses = customGreetings.stream()
            .map(greetingMapper::toResponse)
            .toList();

        return ResponseEntity.ok(responses);
    }

    // === TEST ENDPOINTS FOR EXCEPTION HANDLING ===

    /**
     * Test endpoint for ResourceNotFoundException (404)
     * Try: GET /api/v1/greetings/101 (will throw 404)
     * Try: GET /api/v1/greetings/50 (will work)
     */
    @GetMapping("/{id}")
    public ResponseEntity<GreetingResponse> getGreetingById(@PathVariable Long id) {
        var greeting = greetingService.getGreetingById(id);
        var response = greetingMapper.toResponse(greeting);
        return ResponseEntity.ok(response);
    }

    /**
     * Test endpoint for IllegalArgumentException (400)
     * Try: GET /api/v1/greetings/test?name=VeryLongNameThatExceedsFiftyCharactersAndShouldFail
     */
    @GetMapping("/test")
    public ResponseEntity<GreetingResponse> getGreetingWithValidation(
        @RequestParam(required = false) String name) {

        // This will throw IllegalArgumentException for names > 50 chars
        if (name != null && name.length() > 50) {
            throw new IllegalArgumentException("Name too long: maximum 50 characters allowed");
        }

        var greeting = greetingService.generateGreeting(name);
        var response = greetingMapper.toResponse(greeting);
        return ResponseEntity.ok(response);
    }

    /**
     * Test endpoint for generic Exception (500)
     * Try: GET /api/v1/greetings/error
     */
    @GetMapping("/error")
    public ResponseEntity<GreetingResponse> triggerError() {
        // This will throw a generic exception
        throw new RuntimeException("This is a test error to demonstrate 500 handling");
    }
}
