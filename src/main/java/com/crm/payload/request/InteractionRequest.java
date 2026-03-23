package com.crm.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class InteractionRequest {

    @NotNull
    private Long customerId;

    @NotBlank
    @Pattern(regexp = "^(CALL|EMAIL|MEETING)$", message = "Type must be CALL, EMAIL or MEETING")
    private String type;

    private String notes;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
