import java.util.*;

public class ExpenseManager {
    private ArrayList<Expense> expenses = new ArrayList<>();
    private final String FILE_NAME = "expenses.txt";
    private double monthlyBudget = 0;
    private Stack<Action> undoStack = new Stack<>();
    private Stack<Action> redoStack = new Stack<>();

    /*public ExpenseManager() {
        loadExpenses();
    }*/

    public void setMonthlyBudget(double budget) {
        this.monthlyBudget = budget;
    }
    //list expenses method
    public void listExpenses() {
    if (expenses.isEmpty()) {
        System.out.println("No expenses to display.");
        return;
        }

    System.out.println("\nYour Expenses:");
    for (int i = 0; i < expenses.size(); i++) {//loops through all expenses
        Expense e = expenses.get(i);//gets (i) expense 
        System.out.println((i + 1) + ". " + e.getCategory() + " | $" + e.getAmount() + " | " + e.getDate());//prints (i) expense
        }
    }
    //add expenses method
    public void addExpense(String category, double amount, String date) {
        Expense expense = new Expense(category, amount, date);
        expenses.add(expense);

        undoStack.push(new Action(Action.Type.ADD, expense));//records action for future use
        redoStack.clear();//nothing to redo if there is no undo
    }
    //remove expenses method
    public void removeExpense(Expense expense) {
        boolean removed = expenses.remove(expense);

        if (!removed) {
            System.out.println("Expense not found.");
            return;
        }

        undoStack.push(new Action(Action.Type.REMOVE, expense));//records action for future use
        redoStack.clear();//nothing to redo if there is no undo
    }

    //used by GUI + console 
    public void removeExpenseByIndex(int index) {
        if (index < 0 || index >= expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }

        Expense expense = expenses.remove(index);

        undoStack.push(new Action(Action.Type.REMOVE, expense));
        redoStack.clear();

        System.out.println("Expense removed.");
    }

    //undo method
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Action action = undoStack.pop();

        //this if statement must do the opposite of whatever user action for the undo to work | dont change this 
        if (action.getType() == Action.Type.ADD) {
            expenses.remove(action.getExpense());//removes whatever the user just added
        } else if (action.getType() == Action.Type.REMOVE) {
            expenses.add(action.getExpense());//adds if the user removed an item
        }
        //this just prints what was redone or undone
        System.out.println("Successfully undid " + action.getType() +" for expense: " +action.getExpense().getCategory() +" $" + action.getExpense().getAmount());

        redoStack.push(action);//redo stack until next addition or whatever
    }

    //redo method
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        Action action = redoStack.pop();

        //same logic as undo but reversed
        if (action.getType() == Action.Type.ADD) {
            expenses.add(action.getExpense());//saves what the user originally added
        } else if (action.getType() == Action.Type.REMOVE) {
            expenses.remove(action.getExpense());//saves what user originally removed
        }
        //thjis just prints what was redone or undone
        System.out.println("Successfully redid " + action.getType() +" for expense: " +action.getExpense().getCategory() +" $" + action.getExpense().getAmount());

        undoStack.push(action);//undo stack has it back now
    }

    //get total helper method
    public double getTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    //shows the expenses with cat-$-date
    public void showCategoryTotals() {
        //initializes hashmap for "cat" + amount and arraylist specifically for date
        HashMap<String, Double> map = new HashMap<>();
        HashMap<String, ArrayList<Expense>> categoryExpenses = new HashMap<>();

        for (Expense e : expenses) {
            String category = e.getCategory();
            double amount = e.getAmount();

            if (map.containsKey(category)) {
                //if category already known it adds
                double currentTotal = map.get(category);
                map.put(category, currentTotal + amount);
            } else {//if category not known
                map.put(category, amount);
                categoryExpenses.put(category, new ArrayList<>());
            }

            categoryExpenses.get(category).add(e);//adds
        }

        System.out.println("\n Spending by Category:");
        //these 2 loops print everything in the hashmap + arraylist
        for (String key : map.keySet()) {//print category + rent 
            String x = key.substring(0, 1).toUpperCase();//upercase first letter
            int len = key.length();
            
            System.out.print(" - " + x + key.substring(1, len) + ": $" + map.get(key));

            //prints out the dates
            ArrayList<Expense> list = categoryExpenses.get(key);//grabs dates
            for (Expense e : list) {
                System.out.println(" | " + e.getDate());//prints date +  newline for next expenses
            }
        }
        System.out.println("---------------");
    }

    //check budget method
    public void checkBudget() {
        //calcualates
        double total = getTotal();
        double leftover = monthlyBudget - total;

        System.out.println("\nTotal spent: $" + total);
        //if money left over print this below
        if (monthlyBudget > 0) {
            System.out.println("-------Budget--------");
            System.out.println("Monthly Budget: $" + monthlyBudget);
            System.out.println("you have $" + leftover + " left to spend or save");
            if (total > monthlyBudget) {//if total spent is greater than budget
                System.out.println("You've exceeded your budget!");
            } else {//if total spent less than budget
                System.out.println("You're within your budget.");
            }
            System.out.println("-------Budget--------");
        }
    }

    //Gui helpers
    public int expenseCount() {
        return expenses.size();
    }

    public Expense getExpenseAt(int index) {
        return expenses.get(index);
    }

    public double getMonthlyBudget() {
    return monthlyBudget;
    }

    public double getLeftOver() {
        return monthlyBudget - getTotal();
    }


    /*private void saveExpenses() {//file to save expenses
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                writer.println(e.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving");
        }
    }


    private void loadExpenses() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                Expense expense = Expense.fromString(reader.nextLine());

                if (expense != null) {
                    expenses.add(expense);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading");
        }
    }*/
}
