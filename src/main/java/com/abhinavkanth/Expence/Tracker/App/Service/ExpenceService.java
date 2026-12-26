package com.abhinavkanth.Expence.Tracker.App.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.abhinavkanth.Expence.Tracker.App.Model.Expence;
import com.abhinavkanth.Expence.Tracker.App.Model.User;

public interface ExpenceService {

   Optional<Expence> findById(Long id);

<<<<<<< HEAD
   Optional<Expence> findByIdAndUser(Long id, User user);

   List<Expence> findExpensesByUser(User user);

   Expence createExpenseForUser(Expence expense, User user);

   Optional<Expence> updateExpenseForUser(Long id, User user, Expence changes);

   boolean deleteExpenseForUser(Long id, User user);

=======
>>>>>>> 7ae1a439c0e5641f26d0b40af41a7865951235ee
   double totalMonthlyExpense(Long userId);

   double totalExpence(Long userId);

   void saveNewExpence(Expence expence);

   List<Expence> viewTransactions();

   long numberOfTransaction(User user);

   String topSpendingCategory(User user);

   double lastTransaction(User user);

   Expence lastTransactionDetails(User user);

   Map<String, Double> getCategoryWiseSpending(User user);

   List<Expence> getExpensesByUser(User user);

   public List<Expence> viewTransactionsByUser(Long userId);
}
