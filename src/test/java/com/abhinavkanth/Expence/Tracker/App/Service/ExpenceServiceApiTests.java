package com.abhinavkanth.Expence.Tracker.App.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;
import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.ExpenceRepository;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class ExpenceServiceApiTests {

    @Mock
    private ExpenceRepository repository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ExpenceServiceImpl service;

    @Test
    void listsOnlyExpensesForTheRequestedUser() {
        User user = user(7L);
        List<Expence> expenses = List.of(expense(1L));
        when(repository.findByUserOrderByDateDesc(user)).thenReturn(expenses);

        assertSame(expenses, service.findExpensesByUser(user));
        verify(repository).findByUserOrderByDateDesc(user);
    }

    @Test
    void createsExpenseAndSetsOwnerFromAuthenticatedUser() {
        User user = user(7L);
        Expence expense = expense(null);
        when(repository.save(expense)).thenReturn(expense);

        Expence created = service.createExpenseForUser(expense, user);

        assertSame(user, created.getUser());
        verify(repository).save(expense);
    }

    @Test
    void updatesOnlyAnExpenseOwnedByTheRequestedUser() {
        User user = user(7L);
        Expence existing = expense(1L);
        existing.setUser(user);
        Expence changes = expense(null);
        changes.setTitle("Updated expense");
        changes.setAmount(350.0);
        when(repository.findByIdAndUser(1L, user)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Optional<Expence> updated = service.updateExpenseForUser(1L, user, changes);

        assertTrue(updated.isPresent());
        assertEquals("Updated expense", existing.getTitle());
        assertEquals(350.0, existing.getAmount());
        assertSame(user, existing.getUser());
        verify(repository).save(existing);
    }

    @Test
    void doesNotUpdateOrDeleteAnExpenseNotOwnedByTheUser() {
        User user = user(7L);
        when(repository.findByIdAndUser(99L, user)).thenReturn(Optional.empty());

        assertFalse(service.updateExpenseForUser(99L, user, expense(null)).isPresent());
        assertFalse(service.deleteExpenseForUser(99L, user));
        verify(repository, never()).save(any(Expence.class));
        verify(repository, never()).delete(any(Expence.class));
    }

    @Test
    void deletesOnlyAnExpenseOwnedByTheUser() {
        User user = user(7L);
        Expence existing = expense(1L);
        when(repository.findByIdAndUser(1L, user)).thenReturn(Optional.of(existing));

        assertTrue(service.deleteExpenseForUser(1L, user));
        verify(repository).delete(existing);
    }

    private static User user(Long id) {
        User user = new User();
        user.setId(id);
        user.setEmail("user@example.com");
        return user;
    }

    private static Expence expense(Long id) {
        Expence expense = new Expence();
        expense.setId(id);
        expense.setTitle("Lunch");
        expense.setAmount(250.0);
        expense.setCategory("Food");
        expense.setDate(Date.valueOf("2026-11-12"));
        expense.setDescription("Lunch expense");
        return expense;
    }
}
