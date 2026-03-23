package com.crm.controller;

import com.crm.models.Customer;
import com.crm.models.Interaction;
import com.crm.payload.request.InteractionRequest;
import com.crm.payload.response.InteractionResponse;
import com.crm.payload.response.MessageResponse;
import com.crm.repository.CustomerRepository;
import com.crm.repository.InteractionRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/interactions")
public class InteractionController {

    @Autowired
    InteractionRepository interactionRepository;

    @Autowired
    CustomerRepository customerRepository;

    // 1. Add interaction
    @PostMapping
    public ResponseEntity<?> addInteraction(@Valid @RequestBody InteractionRequest interactionRequest) {
        Optional<Customer> customerOpt = customerRepository.findById(interactionRequest.getCustomerId());

        if (!customerOpt.isPresent()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Customer not found!"));
        }

        Interaction interaction = new Interaction(
                customerOpt.get(),
                interactionRequest.getType(),
                interactionRequest.getNotes());

        interactionRepository.save(interaction);
        return ResponseEntity.ok(new MessageResponse("Interaction added successfully!"));
    }

    // 2. View interactions per customer
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getCustomerInteractions(@PathVariable Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Customer not found!"));
        }

        List<Interaction> interactions = interactionRepository.findByCustomerIdOrderByInteractionDateDesc(customerId);

        List<InteractionResponse> response = interactions.stream().map(inter -> new InteractionResponse(
                inter.getId(),
                inter.getCustomer().getId(),
                inter.getCustomer().getFirstName() + " " + inter.getCustomer().getLastName(),
                inter.getType(),
                inter.getNotes(),
                inter.getInteractionDate())).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // 3. View recent interactions for Dashboard
    @GetMapping("/recent")
    public ResponseEntity<?> getRecentInteractions() {
        List<Interaction> interactions = interactionRepository.findTop5ByOrderByInteractionDateDesc();

        List<InteractionResponse> response = interactions.stream().map(inter -> new InteractionResponse(
                inter.getId(),
                inter.getCustomer().getId(),
                inter.getCustomer().getFirstName() + " " + inter.getCustomer().getLastName(),
                inter.getType(),
                inter.getNotes(),
                inter.getInteractionDate())).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}
