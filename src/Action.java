public class Action {
    public enum Type {//enum for redo and undo
        ADD,
        REMOVE
        //,EDIT
    }
    //both fields for action + expense
    private Type type;
    private Expense expense;

    public Action(Type type, Expense expense) {//creates an action (kinda like eventbuttonlistener in javascript)
        this.type = type;//initializes the type
        this.expense = expense;//initializes the expense
    }

    //getters
    public Type getType() {
        return type;
    }

    public Expense getExpense() {
        return expense;
    }
}
