package com.crm.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

@Entity
@Table(name = "interactions")
@Data
@NoArgsConstructor
public class Interaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    @JsonIgnore
    private Customer customer;

    @NotBlank
    @Column(length = 20)
    private String type; // CALL, EMAIL, MEETING

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "interaction_date", updatable = false)
    private LocalDateTime interactionDate = LocalDateTime.now();

    public Interaction(Customer customer, String type, String notes) {
        this.customer = customer;
        this.type = type;
        this.notes = notes;
    }
}
