import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        System.out.println("===== PERSONAL EXPENSE TRACKER =====");
        
        //moneybudget
            double monthlybudget = moneybudgetHelper(sc);
            manager.setMonthlyBudget(monthlybudget);

        // main menu loop below
        while (true) {
            Thread.sleep(1300);
            System.out.println("\nMenu:");
            System.out.println("1. Add Expense");
            System.out.println("2. Show Total Spending");
            System.out.println("3. Show Spending by Category");
            System.out.println("4. Check Budget Status");
            System.out.println("5. Remove an expense");
            System.out.println("6. Undo");
            System.out.println("7. Redo");
            System.out.println("8. Delete your current file (coming soon)");
            System.out.println("9. Exit");

            int choice = choiceHelper(sc);

            switch (choice) {
                case 1 -> {
                    String category = categoryHelper(sc);
                    double amount = amountHelper(sc);
                    String date = dateHelper(sc);

                    manager.addExpense(category, amount, date);

                    double leftOver = monthlybudget - manager.getTotal();
                    System.out.println("Expense added!\nYou have $" + leftOver + " left");
                }

                case 2 -> {
                    System.out.println("Total Spent: $" + manager.getTotal());
                }
                case 3 -> {
                    manager.showCategoryTotals();
                }
                case 4 -> {
                    manager.checkBudget();
                }
                case 5 -> {
                    manager.listExpenses();

                    System.out.print("Enter the number of the expense to remove: ");
                    if (sc.hasNextInt()) {
                        int index = sc.nextInt();
                        sc.nextLine();

                        manager.removeExpenseByIndex(index - 1);

                        double leftOver = monthlybudget - manager.getTotal();
                        System.out.println("You have $" + leftOver + " left");
                    } else {
                        System.out.println("Please enter a valid number.");
                        sc.nextLine();
                    }
                }

                case 6 -> {
                    manager.undo();
                    double leftOver = monthlybudget - manager.getTotal();
                    System.out.println("You have $" + leftOver + " left");
                }

                case 7 -> {
                    manager.redo();
                    double leftOver = monthlybudget - manager.getTotal();
                    System.out.println("You have $" + leftOver + " left");
                }

                case 8 -> {
                    System.out.println("Delete feature is coming soon.");
                    //make soon
                }

                case 9 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    public static void moneybudgetMaker(Scanner sc){

    }
    // ======== HELPERS ========
    public static double moneybudgetHelper(Scanner sc) {
       // try{
        while (true) {
            System.out.print("Enter your monthly budget: $");

            if (sc.hasNextDouble()) {
                double moneybudget = sc.nextDouble();
                sc.nextLine(); 

                if (moneybudget < 0) {
                    System.out.println("Budget can't be negative.");
                    continue;
                }

                if (moneybudget >= 1_000_000) {
                    System.out.println("We can't handle numbers that high (must be < 1,000,000).");
                    continue;
                }

                return moneybudget;
            } else {
                System.out.println("Enter a valid number (no letters).");
                sc.nextLine(); // discard invalid input
            }
        }
       /*  }catch(InputMismatchException e){//flag here just incase
            System.out.println("Enter a valid number(no letters)");
            sc.nextLine();
        }*/
    }
    


    //helper for choice
    public static int choiceHelper(Scanner sc) {
        while (true) {
            System.out.print("Choose an option: ");
            if (sc.hasNextInt()) {
                int choice = sc.nextInt();
                sc.nextLine();
                return choice;
            } else {
                System.out.println("You need to enter numbers only");
                sc.nextLine();
            }
        }
    }
    //helper for category
    public static String categoryHelper(Scanner sc) {
        while (true) {
            System.out.print("Category: ");
            String category = sc.nextLine().trim();//removes whitespace

            if (category.isEmpty()) {
                System.out.println("Don't enter an empty category. Try again.");
                continue;
            }
            if (category.matches(".*\\d.*")) {//no digits allowed in the string
                System.out.println("dont enter numbers only valid words.");
                continue;
            }
            return category;
        }
    }

    //category helper
    public static boolean categoryHelper(String x) {
        if (x == null){
          return false;  
        }
        String s = x.trim();
        if (s.isEmpty()){
             return false;
        }
        return !s.matches(".*\\d.*");    
        /*(\\d) represents digit basically what this does is it makes sure no digit is before 
        or after the word basically means no # allowed
        */
        }

    //helper afor amount
    public static double amountHelper(Scanner sc) {
        while (true) {
            System.out.print("Amount: $");
            if (sc.hasNextDouble()) {
                double amount = sc.nextDouble();
                sc.nextLine();

                if (amount < 0) {
                    System.out.println("cant be negative.");
                    continue;
                }
                if (amount >= 10000000) {
                    System.out.println("too large the limit is 10,000,000");
                    continue;
                }
                return amount;
            } else {
                System.out.println("Enter a valid number for amount (e.g., 12.50).");
                sc.nextLine();
            }
        }
    }

    //helper for date yyyy-mm-dd format only
    public static String dateHelper(Scanner sc) {
        DateTimeFormatter strictIso = new DateTimeFormatterBuilder().appendPattern("uuuu-MM-dd").toFormatter().withResolverStyle(ResolverStyle.STRICT);

        while (true) {
            System.out.print("Date (YYYY-MM-DD): ");
            String date = sc.nextLine().trim();
            try {
                LocalDate.parse(date, strictIso);//vadiates
                return date;
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date. Use YYYY-MM-DD (e.g., 2025-02-28) and a real calendar date.");
            }
        }
    }
}
