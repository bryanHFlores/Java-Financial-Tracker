import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Expense {

    private String category;
    private double amount;
    private String date;

    public Expense(String category, double amount, String date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    //getters
    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    //converts an expense into a string for saving to a file
    @Override
    public String toString() {
        return category + "," + amount + "," + date;
    }

    //creates an Expense object from a saved file
    public static Expense fromString(String line) {
        String[] parts = line.split(",");

        if (parts.length != 3) {
            return null;
        }

        String category = parts[0].trim();//index0
        String amountString = parts[1].trim();//index1
        String date = parts[2].trim();//index2

        //validates categor
        if (!App.categoryHelper(category)) {
            return null;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountString);
        } catch (NumberFormatException e) {//incase of non int
            return null;
        }

        // limit accounts
        if (amount < 0 || amount >= 10000000) {
            return null;
        }

        //checker for date format  + real calendar date
        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            return null;
        }

        Expense expense = new Expense(category, amount, date);//makes expense
        return expense;
    }
}
