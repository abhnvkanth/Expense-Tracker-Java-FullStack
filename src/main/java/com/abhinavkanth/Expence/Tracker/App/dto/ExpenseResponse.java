package com.abhinavkanth.Expence.Tracker.App.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;

public record ExpenseResponse(
        Long id,
        String title,
        double amount,
        String category,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate date,
        String description) {

    public static ExpenseResponse from(Expence expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getDate() == null ? null : expense.getDate().toLocalDate(),
                expense.getDescription());
    }
}
