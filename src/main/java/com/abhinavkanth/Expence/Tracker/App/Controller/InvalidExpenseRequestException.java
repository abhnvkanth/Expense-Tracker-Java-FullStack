package com.abhinavkanth.Expence.Tracker.App.Controller;

import java.util.Map;

public class InvalidExpenseRequestException extends RuntimeException {
    private final Map<String, String> details;

    public InvalidExpenseRequestException(Map<String, String> details) {
        super("Invalid expense request");
        this.details = Map.copyOf(details);
    }

    public Map<String, String> getDetails() {
        return details;
    }
}
