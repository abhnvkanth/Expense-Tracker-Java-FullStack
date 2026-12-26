package com.abhinavkanth.Expence.Tracker.App.Service;

import java.util.Optional;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List; // ✅ Correct List
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;
import com.abhinavkanth.Expence.Tracker.App.Model.User;
import com.abhinavkanth.Expence.Tracker.App.Repository.ExpenceRepository;
import com.abhinavkanth.Expence.Tracker.App.Repository.UserRepository;

@Service
public class ExpenceServiceImpl implements ExpenceService {
    @Autowired
    ExpenceRepository repo;
    @Autowired
    UserRepository userRepo;

    @Override
    public Optional<Expence> findById(Long id) {
        Optional<Expence> ExpenceId = repo.findById(id);
        return ExpenceId;
    }

    @Override
<<<<<<< HEAD
    public Optional<Expence> findByIdAndUser(Long id, User user) {
        return repo.findByIdAndUser(id, user);
    }

    @Override
    public List<Expence> findExpensesByUser(User user) {
        return repo.findByUserOrderByDateDesc(user);
    }

    @Override
    public Expence createExpenseForUser(Expence expense, User user) {
        expense.setUser(user);
        return repo.save(expense);
    }

    @Override
    public Optional<Expence> updateExpenseForUser(Long id, User user, Expence changes) {
        return repo.findByIdAndUser(id, user).map(existing -> {
            existing.setTitle(changes.getTitle());
            existing.setAmount(changes.getAmount());
            existing.setCategory(changes.getCategory());
            existing.setDate(changes.getDate());
            existing.setDescription(changes.getDescription());
            return repo.save(existing);
        });
    }

    @Override
    public boolean deleteExpenseForUser(Long id, User user) {
        return repo.findByIdAndUser(id, user).map(expense -> {
            repo.delete(expense);
            return true;
        }).orElse(false);
    }

    @Override
=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    public double totalMonthlyExpense(Long userId) {
        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int year = today.getYear();

        Double total = repo.findMonthlyTotalByUser(userId, month, year);
        return total != null ? total : 0.0;
    }

    @Override
    public void saveNewExpence(Expence expence) {
        repo.save(expence);
    }

    @Override
    public List<Expence> viewTransactions() {
        return repo.findAll();
    }

    @Override
    public long numberOfTransaction(User loggedInUser) {
<<<<<<< HEAD
        LocalDate today = LocalDate.now();
        return repo.countByUserAndDateBetween(loggedInUser,
                java.sql.Date.valueOf(today.withDayOfMonth(1)),
                java.sql.Date.valueOf(today.withDayOfMonth(today.lengthOfMonth())));
=======
        return repo.countByUser(loggedInUser);
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    }

    @Override
    public String topSpendingCategory(User user) {
        List<Object[]> result = repo.findCategorySpending(user);
        if (!result.isEmpty()) {
            return result.get(0)[0].toString(); // category name
        }
        return "No Expense Yet";
    }

    @Override
    public double lastTransaction(User user) {
        Expence lastExp = repo.findTopByUserOrderByIdDesc(user); // to get the last expence row
        if (lastExp != null) {
            return lastExp.getAmount();
        }
        return 0.0;
    }

    @Override
    public Expence lastTransactionDetails(User user) {
        Expence lastTransactionDetails = repo.findTopByUserOrderByIdDesc(user); // to get the last expence row
        if (lastTransactionDetails != null) {
            return lastTransactionDetails;
        }
        return null;

    }

    @Override
    public Map<String, Double> getCategoryWiseSpending(User user) {
        List<Object[]> data = repo.getCategoryWiseSpending(user);
        Map<String, Double> result = new HashMap<>();
        for (Object[] row : data) {
            String category = (String) row[0];
            Double total = (Double) row[1];
            result.put(category, total);
        }
        return result;
    }

    @Override
    public List<Expence> getExpensesByUser(User user) {
        return repo.findByUser(user);
    }

    public List<Expence> viewTransactionsByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public double totalExpence(Long userId) {
<<<<<<< HEAD
        Double total = repo.totalExpence(userId);
        return total != null ? total : 0.0;
=======
        return repo.totalExpence(userId);
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
    }

}
