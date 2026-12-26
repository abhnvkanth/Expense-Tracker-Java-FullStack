package com.abhinavkanth.Expence.Tracker.App.Controller;

import java.net.URI;
import java.security.Principal;
import java.sql.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;
import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Service.ExpenceService;
import com.abhinavkanth.Expence.Tracker.App.Service.UserService;
import com.abhinavkanth.Expence.Tracker.App.dto.ExpenseRequest;
import com.abhinavkanth.Expence.Tracker.App.dto.ExpenseResponse;


@RestController
@RequestMapping("/api/expenses")
public class ExpenseApiController {

    private final ExpenceService expenseService;
    private final UserService userService;

    public ExpenseApiController(ExpenceService expenseService, UserService userService) {
        this.expenseService = expenseService;
        this.userService = userService;
    }

    @GetMapping
    public List<ExpenseResponse> getExpenses(Principal principal) {
        User user = currentUser(principal);
        return expenseService.findExpensesByUser(user).stream()
                .map(ExpenseResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpense(@PathVariable Long id, Principal principal) {
        return expenseService.findByIdAndUser(id, currentUser(principal))
                .map(ExpenseResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @RequestBody ExpenseRequest request, Principal principal) {
        validate(request);
        Expence created = expenseService.createExpenseForUser(toEntity(request), currentUser(principal));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(ExpenseResponse.from(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable Long id, @RequestBody ExpenseRequest request, Principal principal) {
        validate(request);
        return expenseService.updateExpenseForUser(id, currentUser(principal), toEntity(request))
                .map(ExpenseResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id, Principal principal) {
        return expenseService.deleteExpenseForUser(id, currentUser(principal))
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private User currentUser(Principal principal) {
        return userService.findByEmail(principal.getName());
    }

    private Expence toEntity(ExpenseRequest request) {
        return Expence.builder()
                .title(request.title().trim())
                .amount(request.amount().doubleValue())
                .category(request.category().trim())
                .date(Date.valueOf(request.date()))
                .description(request.description())
                .build();
    }

    private void validate(ExpenseRequest request) {
        java.util.Map<String, String> errors = new java.util.LinkedHashMap<>();
        if (request == null || request.title() == null || request.title().isBlank()) {
            errors.put("title", "Title is required.");
        } else if (request.title().length() > 255) {
            errors.put("title", "Title must be 255 characters or fewer.");
        }
        if (request == null || request.amount() == null || request.amount().signum() <= 0
                || !Double.isFinite(request.amount().doubleValue())) {
            errors.put("amount", "Amount must be a finite number greater than zero.");
        }
        if (request == null || request.category() == null || request.category().isBlank()) {
            errors.put("category", "Category is required.");
        } else if (request.category().length() > 255) {
            errors.put("category", "Category must be 255 characters or fewer.");
        }
        if (request != null && request.description() != null && request.description().length() > 255) {
            errors.put("description", "Description must be 255 characters or fewer.");
        }
        if (request == null || request.date() == null) {
            errors.put("date", "Date is required and must use yyyy-MM-dd format.");
        }
        if (!errors.isEmpty()) {
            throw new InvalidExpenseRequestException(errors);
        }
    }
}
