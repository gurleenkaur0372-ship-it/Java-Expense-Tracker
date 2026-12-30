package java_expense_tracker;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseManager {

    private List<Expense> ex;

    public ExpenseManager() {
        ex = new ArrayList<>();
    }

    public void addExpense(Expense e) {
        ex.add(e);
    }

    public void display() {

        for (int i = 0; i < ex.size(); i++) {

            System.out.println("Expense Number: " + (i + 1));
            System.out.println("Amount: " + ex.get(i).getAmount());
            System.out.println("Description: " + ex.get(i).getdes());
            System.out.println("Date: " + ex.get(i).getDate());
            System.out.println("Category: " + ex.get(i).getCategory());

            System.out.println("-----------------");
        }
    }

    public void showCategoryTotals() {

        Map<String, Double> totals = new HashMap<>();

        for (Expense e : ex) {

            String cat = e.getCategory();

            totals.put(cat, totals.getOrDefault(cat, 0.0) + e.getAmount());
        }

        for (String cat : totals.keySet()) {
            System.out.println(cat + " : " + totals.get(cat));
        }
    }

    public List<Expense> getExpenses() {
        return ex;
    }

    public void deleteExpense(int index) {

        if (index >= 0 && index < ex.size()) {
            ex.remove(index);
        }
    }

    public void updateExpense(int index, Expense e) {

        if (index >= 0 && index < ex.size()) {
            ex.set(index, e);
        }
    }

    //public void remove() {

    //     Scanner sc = new Scanner(System.in);

    //     System.out.println("Enter the expense number you want to remove:");

    //     int n = sc.nextInt();

    //     if (n > 0 && n <= ex.size()) {

    //         ex.remove(n - 1);

    //         System.out.println("Expense removed successfully");

    //     } else {

    //         System.out.println("You entered a wrong expense number");
    //     }
    // }

    public void savetofile(String file) {

        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream(file))) {

            oos.writeObject(ex);

            System.out.println("Expenses saved successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void loadfile(String file) {

        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(file))) {

            ex = (List<Expense>) ois.readObject();

            System.out.println("Expenses loaded successfully");

        } catch (FileNotFoundException e) {

            System.out.println("No previous expense file found. Starting fresh.");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}