package java_expense_tracker;

import java.awt.BorderLayout;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class ExpensetrackerGUI extends JFrame {

    private JTextField txtAmount;
    private JTextField txtDescription;
    private JTextField txtCategory;
    private JTextField txtDate;

    private JTable expenseTable;
    private DefaultTableModel tableModel;

    private ExpenseManager expenseManager;

    public ExpensetrackerGUI() {

        expenseManager = new ExpenseManager();
        expenseManager.loadfile("expenses.ser");

        setTitle("Expense Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel inputPanel = new JPanel();

        inputPanel.add(new JLabel("Amount:"));
        txtAmount = new JTextField(10);
        inputPanel.add(txtAmount);

        inputPanel.add(new JLabel("Description:"));
        txtDescription = new JTextField(15);
        inputPanel.add(txtDescription);

        inputPanel.add(new JLabel("Category:"));
        txtCategory = new JTextField(10);
        inputPanel.add(txtCategory);

        inputPanel.add(new JLabel("Date:"));
        txtDate = new JTextField(10);
        inputPanel.add(txtDate);

        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("EDIT");
        JButton btnDelete = new JButton("DELETE");
        JButton btnSummary = new JButton("Summary");

        inputPanel.add(btnAdd);
        inputPanel.add(btnEdit);
        inputPanel.add(btnDelete);
        inputPanel.add(btnSummary);

        tableModel = new DefaultTableModel(
            new Object[]{"Amount", "Description", "Category", "Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        expenseTable = new JTable(tableModel);

        JScrollPane tableScroll = new JScrollPane(expenseTable);

        setLayout(new BorderLayout());

        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        expenseTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = expenseTable.getSelectedRow();

                if (selectedRow != -1) {

                    int row = expenseTable.convertRowIndexToModel(selectedRow);

                    txtAmount.setText(tableModel.getValueAt(row, 0).toString());
                    txtDescription.setText(tableModel.getValueAt(row, 1).toString());
                    txtCategory.setText(tableModel.getValueAt(row, 2).toString());
                    txtDate.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        btnAdd.addActionListener(e -> {

            if (addExpense()) {
                expenseManager.savetofile("expenses.ser");
            }
        });

        btnEdit.addActionListener(e -> {

            if (editExpense()) {
                expenseManager.savetofile("expenses.ser");
            }
        });

        btnDelete.addActionListener(e -> {

            if (deleteExpense()) {
                expenseManager.savetofile("expenses.ser");
            }
        });

        btnSummary.addActionListener(e -> {
            showSummary();
        });

        refreshTable();

        setVisible(true);
    }

    private boolean addExpense() {

        String amountstr = txtAmount.getText().trim();
        String description = txtDescription.getText().trim();
        String category = txtCategory.getText().trim();
        String date = txtDate.getText().trim();

        if (amountstr.isEmpty() || description.isEmpty()
                || category.isEmpty() || date.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please provide amount, description, category and date",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);

            return false;
        }

        try {

            double amount = Double.parseDouble(amountstr);

            if (amount <= 0) {

                JOptionPane.showMessageDialog(this, "Amount must be positive");
                return false;
            }

            expenseManager.addExpense(
                new Expense(amount, description, date, category));

            refreshTable();
            clearFields();

            return true;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Invalid amount",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    private boolean editExpense() {

        int selectedRow = expenseTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                "Select a row first",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);

            return false;
        }

        String amountstr = txtAmount.getText().trim();
        String description = txtDescription.getText().trim();
        String category = txtCategory.getText().trim();
        String date = txtDate.getText().trim();

        if (amountstr.isEmpty() || description.isEmpty()
                || category.isEmpty() || date.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please provide amount, description, category and date");

            return false;
        }

        try {

            double amount = Double.parseDouble(amountstr);

            if (amount <= 0) {

                JOptionPane.showMessageDialog(this, "Amount must be positive");
                return false;
            }

            int row = expenseTable.convertRowIndexToModel(selectedRow);

            expenseManager.updateExpense(
                row,
                new Expense(amount, description, date, category));

            refreshTable();
            clearFields();

            return true;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Invalid amount",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    private boolean deleteExpense() {

        int selectedRow = expenseTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this, "Select a row first");

            return false;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this expense?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            int row = expenseTable.convertRowIndexToModel(selectedRow);

            expenseManager.deleteExpense(row);

            refreshTable();
            clearFields();

            return true;
        }

        return false;
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Expense e : expenseManager.getExpenses()) {

            tableModel.addRow(new Object[]{
                e.getAmount(),
                e.getdes(),
                e.getCategory(),
                e.getDate()
            });
        }
    }

    private void clearFields() {

        txtAmount.setText("");
        txtDescription.setText("");
        txtCategory.setText("");
        txtDate.setText("");

        expenseTable.clearSelection();
    }

    private void showSummary() {

        Map<String, Double> totals = new HashMap<>();

        for (Expense e : expenseManager.getExpenses()) {

            String category = e.getCategory();

            totals.put(category,
                totals.getOrDefault(category, 0.0) + e.getAmount());
        }

        StringBuilder summary = new StringBuilder();

        for (String category : totals.keySet()) {

            summary.append(category)
                   .append(" : ")
                   .append(totals.get(category))
                   .append("\n");
        }

        if (summary.length() == 0) {
            summary.append("No expenses available.");
        }

        JOptionPane.showMessageDialog(this,
            summary.toString(),
            "Expense Summary",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(ExpensetrackerGUI::new);
    }
}