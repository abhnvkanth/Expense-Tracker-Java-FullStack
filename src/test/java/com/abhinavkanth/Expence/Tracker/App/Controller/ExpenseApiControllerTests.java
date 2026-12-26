package com.abhinavkanth.Expence.Tracker.App.Controller;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.lenient;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;
import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Service.ExpenceService;
import com.abhinavkanth.Expence.Tracker.App.Service.UserService;

@ExtendWith(MockitoExtension.class)
class ExpenseApiControllerTests {

    @Mock
    private ExpenceService expenseService;

    @Mock
    private UserService userService;

    private MockMvc mvc;
    private User user;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(new ExpenseApiController(expenseService, userService))
                .setControllerAdvice(new ExpenseApiExceptionHandler())
                .setMessageConverters(new MappingJackson2HttpMessageConverter(new ObjectMapper().findAndRegisterModules()))
                .build();
        user = new User();
        user.setId(7L);
        user.setEmail("demo@example.com");
        lenient().when(userService.findByEmail("demo@example.com")).thenReturn(user);
    }

    @Test
    void getListReturnsOnlyServiceResultsForCurrentUser() throws Exception {
        when(expenseService.findExpensesByUser(user)).thenReturn(List.of(expense(11L)));

        mvc.perform(get("/api/expenses").principal(this::principalName))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(11)))
                .andExpect(jsonPath("$[0].date", is("2026-11-12")))
                .andExpect(jsonPath("$[0].user").doesNotExist());

        verify(expenseService).findExpensesByUser(user);
    }

    @Test
    void getByIdReturnsNotFoundForMissingOrUnownedExpense() throws Exception {
        when(expenseService.findByIdAndUser(99L, user)).thenReturn(Optional.empty());

        mvc.perform(get("/api/expenses/99").principal(this::principalName))
                .andExpect(status().isNotFound());
    }

    @Test
    void postCreatesOwnedExpenseAndReturnsLocation() throws Exception {
        Expence created = expense(12L);
        when(expenseService.createExpenseForUser(any(Expence.class), same(user))).thenReturn(created);

        mvc.perform(post("/api/expenses")
                        .principal(this::principalName)
                        .contentType("application/json")
                        .content(validJson()))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/expenses/12"))
                .andExpect(jsonPath("$.id", is(12)))
                .andExpect(jsonPath("$.title", is("Lunch")));

        verify(expenseService).createExpenseForUser(any(Expence.class), same(user));
    }

    @Test
    void postRejectsInvalidDataWithBadRequest() throws Exception {
        mvc.perform(post("/api/expenses")
                        .principal(this::principalName)
                        .contentType("application/json")
                        .content("{\"title\":\" \",\"amount\":0,\"category\":\"\",\"date\":null}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error", is("Invalid request data")))
                .andExpect(jsonPath("$.details.amount").exists());
    }

    @Test
    void putUpdatesOwnedExpense() throws Exception {
        when(expenseService.updateExpenseForUser(org.mockito.ArgumentMatchers.eq(11L), same(user), any(Expence.class)))
                .thenReturn(Optional.of(expense(11L)));

        mvc.perform(put("/api/expenses/11")
                        .principal(this::principalName)
                        .contentType("application/json")
                        .content(validJson()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(11)));
    }

    @Test
    void deleteReturnsNoContentForOwnedExpense() throws Exception {
        when(expenseService.deleteExpenseForUser(11L, user)).thenReturn(true);

        mvc.perform(delete("/api/expenses/11").principal(this::principalName))
                .andExpect(status().isNoContent());
    }

    private String principalName() {
        return "demo@example.com";
    }

    private static String validJson() {
        return "{\"title\":\"Lunch\",\"amount\":250,\"category\":\"Food\","
                + "\"date\":\"2026-11-12\",\"description\":\"Lunch expense\"}";
    }

    private static Expence expense(Long id) {
        return Expence.builder()
                .id(id)
                .title("Lunch")
                .amount(250.0)
                .category("Food")
                .date(Date.valueOf("2026-11-12"))
                .description("Lunch expense")
                .build();
    }
}
