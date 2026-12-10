import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AppGUI extends JFrame {
    //initializing all variabls at top
    private final ExpenseManager manager;

    //user input data boxes
    private final JTextField categoryField = new JTextField(12);
    private final JTextField amountField = new JTextField(8);
    private final JTextField dateField = new JTextField(10);
    private final JTextField budgetField = new JTextField(8);

    //seting up the boxes above the expense chart or box
    private final JLabel totalLabel = new JLabel("Total Spent: $0.0");
    private final JLabel budgetLabel = new JLabel("Budget: $0.0");
    private final JLabel leftoverLabel = new JLabel("Left: $0.0");

    //adding the progress bar + parameters
    private final JProgressBar budgetBar = new JProgressBar(0, 100);

    //finally adding the table + modle
    private final DefaultTableModel model;
    private final JTable table;
    //----alll variables above----

    //private boolean darkMode = false; 
    //i believe i won't have time to add darkmode

    public AppGUI() {
        //settin the title for gui + setting up manager
        super("Personal Expense Tracker");
        this.manager = new ExpenseManager();

        // setup table with 3 column headers but with 0 rows
        model = new DefaultTableModel(new Object[]{"Category", "Amount", "Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; //uneditable table from user pov
            }
        };
        table = new JTable(model);//connects table
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//single sleection

        //fonts
        Font uiFont = new Font("SansSerif", Font.PLAIN, 14);
        Font headerFont = new Font("SansSerif", Font.BOLD, 14);

        //makes the font into the variables above
        categoryField.setFont(uiFont);
        amountField.setFont(uiFont);
        dateField.setFont(uiFont);
        budgetField.setFont(uiFont);
        
        totalLabel.setFont(headerFont);
        budgetLabel.setFont(headerFont);
        leftoverLabel.setFont(headerFont);

        table.setFont(uiFont);
        table.setRowHeight(26);//setting row height
        table.setFillsViewportHeight(true);//for exmpty space
        table.getTableHeader().setReorderingAllowed(false);//no dragging
        table.getTableHeader().setFont(headerFont);
        //font into variables completed

        //column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(260);//category
        table.getColumnModel().getColumn(1).setPreferredWidth(120);//amount
        table.getColumnModel().getColumn(2).setPreferredWidth(160);//date

        //progress bar setup to show text inside it(incase fullscreen btw)
        budgetBar.setFont(uiFont);
        budgetBar.setStringPainted(true);
        budgetBar.setPreferredSize(new Dimension(750, 26));

        //add outer padding to the whole window
        getRootPane().setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //this part builds first then returns
        setLayout(new BorderLayout(10, 10));//add spacing
        add(buildTopPanel(), BorderLayout.NORTH);//this is the top part of the program
        add(new JScrollPane(table), BorderLayout.CENTER);//the actual table w/expenses
        add(buildBottomPanel(), BorderLayout.SOUTH);//the action buttons 

        //window popup settings
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 520);//can't be any smaller or buttons glitch DO not change
        setLocationRelativeTo(null);

        refreshTableAndLabels();//updates the entire table
    }

    //setting up the top part
    private JPanel buildTopPanel() {//2 row 1 col 8x8px
        JPanel top = new JPanel(new GridLayout(2, 1, 8, 8));

        //budget thing
        JPanel budgetPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));//alligned leftwards
        budgetPanel.add(new JLabel("Monthly Budget: $"));
        budgetPanel.add(budgetField);//user input

        JButton setBudgetBtn = new JButton("Set Budget");//setting the button
        setBudgetBtn.addActionListener(new ActionListener() {//making it an action
         @Override//override because interface
            public void actionPerformed(ActionEvent e) {
                setBudget();//when clicked: call the variable
            }
        });
        //adds buttons
        budgetPanel.add(setBudgetBtn);//pannel

        budgetPanel.add(Box.createHorizontalStrut(15));//addspace
        budgetPanel.add(budgetLabel);//budget amount

        budgetPanel.add(Box.createHorizontalStrut(15));//space
        budgetPanel.add(totalLabel);//total

        budgetPanel.add(Box.createHorizontalStrut(15));//etc etc
        budgetPanel.add(leftoverLabel);

        budgetPanel.add(Box.createHorizontalStrut(15));
        budgetPanel.add(budgetBar);

        budgetPanel.setBorder(BorderFactory.createTitledBorder("Budget"));//title of this top section

        //expenses rows(this is the add expense thing)(all of this is user input based)
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.add(new JLabel("Category:"));//row name
        addPanel.add(categoryField);//user input

        addPanel.add(new JLabel("Amount:"));//row name
        addPanel.add(amountField);

        addPanel.add(new JLabel("Date (YYYY-MM-DD):"));//row name
        addPanel.add(dateField);

        JButton addBtn = new JButton("Add Expense");//add expense button
        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addExpense();//when clicked go to this method 
            }
        });
        addPanel.add(addBtn);//adds all buttons

        addPanel.setBorder(BorderFactory.createTitledBorder("Add Expense"));//titlte
        top.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));//add spacing all around 

        top.add(budgetPanel);
        top.add(addPanel);
        return top;//goes to where it was called
    }

    //everything that happens above now happened below
    private JPanel buildBottomPanel() {
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        //remove selected button
        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelected();
            }
        });
        bottom.add(removeBtn);
        //undo button
        JButton undoBtn = new JButton("Undo");
        undoBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {//onclick
                manager.undo();
                refreshTableAndLabels();//refreshes table
            }
        });
        bottom.add(undoBtn);
        //redo button
        JButton redoBtn = new JButton("Redo");
        redoBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {//onclick
                manager.redo();
                refreshTableAndLabels();//refreshes table
            }
        });
        bottom.add(redoBtn);

        JButton summaryBtn = new JButton("Print Category Summary (in console)");
        summaryBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manager.showCategoryTotals();//in console for now(dont know how to make another popup for it)
            }
        });
        bottom.add(summaryBtn);

        bottom.setBorder(BorderFactory.createTitledBorder("Actions"));//now makes the title
        return bottom;
    }

    //setbudget text field
    private void setBudget() {
        String text = budgetField.getText().trim();//removes whitespace + gets user input
        if (text.isEmpty()) {//if no input
            showError("Enter a budget.");
            return;
        }
        //try method to conver to string
        try {
            double budget = Double.parseDouble(text);
            if (budget < 0) {
                showError("Budget can't be negative.");
                return;
            }

            //actually sets it + refreshes the table
            manager.setMonthlyBudget(budget);
            refreshTableAndLabels();
        } catch (NumberFormatException ex) {
            showError("Budget must be a number (example: 500 or 500.00).");
        }
    }

    //takes user input
    private void addExpense() {
        //grabs all + removes whitespace
        String category = categoryField.getText().trim();
        String amountText = amountField.getText().trim();
        String date = dateField.getText().trim();

        //checkers below
        if (category.isEmpty()) {
            showError("Category can't be empty.");
            return;
        }

        if (!App.categoryHelper(category)) {
            showError("Category must be words only (no numbers/symbols).");
            return;
        }
        //amount
        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException ex) {
            showError("Amount must be a number (no strings).");
            return;
        }

        if (amount < 0 || amount >= 10000000) {
            showError("Amount must be between 0-9.999million");
            return;
        }
        //date
        if (date.length() != 10) {
            showError("Date must look like YYYY-MM-DD (example: 2025-02-28).");
            return;
        }

        manager.addExpense(category, amount, date);//stores it
        clearInputs();
        refreshTableAndLabels();//prints it
    }
    //method to remove selected row(single selection)
    private void removeSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {//-1 if no row selected
            showError("Select an expense row to remove.");
            return;
        }

        manager.removeExpenseByIndex(row);
        refreshTableAndLabels();//prints it without it
    }
    //prints everything 
    private void refreshTableAndLabels() {
        model.setRowCount(0);
        //loops through class to get the 3 differnet data types inside it
        //in other words it loops through expenses and expenses has 3 different data types
        for (int i = 0; i < manager.expenseCount(); i++) {
            Expense e = manager.getExpenseAt(i);
            //make object to store the 3 different data types: amoutn categroy date
            Object[] rowData = new Object[3];
            rowData[0] = e.getCategory();
            rowData[1] = e.getAmount();
            rowData[2] = e.getDate();

            model.addRow(rowData);//adds it
        }
        //makes local variables connecting it to getters
        double total = manager.getTotal();
        double budget = manager.getMonthlyBudget();
        double left = manager.getLeftOver();
        //sets the variables above the expense table basically
        totalLabel.setText("Total Spent: $" + total);
        budgetLabel.setText("Budget: $" + budget);
        leftoverLabel.setText("Left: $" + left);

        //color logic for budget
        if (budget <= 0) {
            //if no budget
            budgetBar.setValue(0);
            budgetBar.setString("Set a budget");//just incase they're full screened
            budgetBar.setForeground(Color.GRAY);

            totalLabel.setForeground(Color.BLACK);
            leftoverLabel.setForeground(Color.BLACK);
            //makes the color neutral
        } else {
            double percentDouble = (total / budget) * 100.0;//make a percentage system
            int percent = (int) Math.round(percentDouble);
            //make loading bar
            int barValue = percent;
            if (barValue < 0) {
                barValue = 0;//0
            }
            if (barValue > 100) {
                barValue = 100;//if exceeds just sets it to 100 might change later
            }

            budgetBar.setValue(barValue);

            if (percent >= 100) {//if over 100% of money used then it
                budgetBar.setString("Over budget (" + percent + "%)");//just  incase they're full screened i added th is
                barValue = 100;
            } else {
                budgetBar.setString("Used " + percent + "%");
            }

            // colors: below 80 green, organge 80-99, red over 100
            if (percent >= 100) {
                budgetBar.setForeground(Color.RED);
                totalLabel.setForeground(Color.RED);
                leftoverLabel.setForeground(Color.RED);
            } else {
                if (percent >= 80) {//if above 80% then make it orange
                    Color orange = new Color(255, 140, 0);
                    budgetBar.setForeground(orange);//orange resembles hazard i think
                    totalLabel.setForeground(orange);
                    leftoverLabel.setForeground(Color.BLACK);
                } else {
                    Color green = new Color(0, 128, 0);
                    budgetBar.setForeground(green);
                    totalLabel.setForeground(Color.BLACK);
                    leftoverLabel.setForeground(green);
                }
            }
        }
    }
    //clear inputs
    private void clearInputs() {
        categoryField.setText("");
        amountField.setText("");
        dateField.setText("");
    }
    //make functrion to sgive error message rather than repeating the exact same code
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        //theme swing
        try {//this will catch and make it look like user OS system
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {//incase of crashes ignore styling error
        }

        //runs on EDT(Event Dispatch Thread)
        SwingUtilities.invokeLater(new Runnable() {
            //EDT needed because the program will hang eventually 
            @Override
            public void run() {
                AppGUI gui = new AppGUI();//initializes
                gui.setVisible(true);//shows window now
            }
        });
    }
}
