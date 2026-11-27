
import java.util.ArrayList;
import java.util.Scanner;
import java.time.YearMonth;


class KharchaApp{

    static double income = 0;
    static double expense = 0;
    static double monthlyBudget = 0.0;
    static ArrayList<Double> incomes = new ArrayList<>();
    static ArrayList<Double> expenses = new ArrayList<>();
    static ArrayList<String> transactions = new ArrayList<>();
        
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String [] args){
        launchApplication();
    }



    public static void launchApplication(){
        
        while (true){
            
        System.out.println("=========================================================================\n");
        System.out.println("                          KHARCHA.EXE");
        System.out.println("             Debug your spending before your bank balance does.");
        System.out.println("\n==========================================================================\n");

        System.out.println("1. ADD INCOME");
        System.out.println("2. ADD EXPENSE");
        System.out.println("3. VIEW ALL TRANSACTIONS");
        System.out.println("4. VIEW ACCOUNT BALANCE");
        System.out.println("5. VIEW EXPENSE SUMMARY");
        System.out.println("6. SET MONTHLY BUDGET");
        System.out.println("7. VIEW MONTHLY BUDGET STATUS");
        System.out.println("8. EXIT");

        System.out.print("\n\nENTER YOUR CHOICE : \n");
        int choice = sc.nextInt();
        switch(choice) {
            case 1 -> addIncome();
            case 2 -> addExpense();
            case 3 -> viewAllTransactions();
            case 4 -> viewAccountBalance();
            case 5 -> viewExpenseSummary();
            case 6 -> setMonthlyBudget();
            case 7 -> viewMonthlyBudgetStatus();
            case 8 -> {exit(); return ;} // Exit the application;

            default -> {
                System.out.println("Invalid choice. Please try again.");
                }
        }
        System.out.println("\n=========================================================================\n");
        }
        
}
    
    public static void addIncome(){
    
    System.out.println("ADD INCOME");
    // Add logic to add income
    System.out.print("Enter income amount to add: ");
    double num = sc.nextDouble();
    income += num;
    incomes.add(num);
    transactions.add("+" + num + " added as income");
    System.out.println("Income added successfully!");
    System.out.println("Total Income: " + income);
}

public static void addExpense(){
    System.out.println("ADD EXPENSE");
    // Add logic to add expense
  
    System.out.print("Enter expense amount to add: ");
    double num = sc.nextDouble();
    expense += num;
    expenses.add(num);
    transactions.add("-" + num + " added as expense");
    System.out.println("Expense added successfully!");
    System.out.println("Total Expense: " + expense);
}
public static void viewAllTransactions(){
    System.out.println("VIEW ALL TRANSACTIONS");
    // Add logic to view all transactions
    if (transactions.isEmpty()) {
        System.out.println("No transactions found.");
    } 
    else {
        for (int i = 0; i<transactions.size(); i++) {
            String transaction = transactions.get(i);
            System.out.println((i+1)+". " + transaction);
        }
        System.out.println("\nTotal Transactions: " + transactions.size());    
        }
    

}
public static void viewAccountBalance(){
    System.out.println("VIEW ACCOUNT BALANCE");
    // Add logic to view account balance
    double balance = income - expense;
    System.out.println("Current Balance: " + balance);
}

public static void viewExpenseSummary(){
    System.out.println("VIEW EXPENSE SUMMARY");
    // Add logic to view expense summary

    //total no of expenses
    System.out.println("Total number of expenses: " +expenses.size());
    System.out.println("Total amount spent: "+expense);
    //average expense
    System.out.println("Average expense: "+(expense/expenses.size()));
}
public static void setMonthlyBudget(){
    System.out.println("SET MONTHLY BUDGET");
    // Add logic to set monthly budget
    System.out.print("Enter your monthly budget: ");
    monthlyBudget = sc.nextDouble();

    System.out.println("Monthly budget set successfully!");
    System.out.println("Your Budget: " + monthlyBudget);
}

public static void exit(){
    System.out.println("EXIT");
   
    // Add logic to exit the application
}

public static void viewCurrentMonth() {

    YearMonth currentMonth = YearMonth.now();

    System.out.println("CURRENT BUDGET MONTH: " + currentMonth);

}

public static void viewMonthlyBudgetStatus() {
    System.out.println("VIEW MONTHLY BUDGET STATUS");
    // Add logic to view monthly budget status
    double remainingBudget = monthlyBudget - expense;
    if (monthlyBudget == 0) {
        System.out.println("Monthly budget is not set.");

    } 
    else {
        System.out.println("Monthly Budget: " + monthlyBudget);
        System.out.println("Total Expenses: " + expense);
        System.out.println("Remaining Budget: " + remainingBudget);
        if (remainingBudget >= 0) {
            System.out.println("You are within your budget.");
        } else {
            System.out.println("You have exceeded your budget.");
        }
        budgetAlert();
    }
    
}

public static void budgetAlert(){
    if (monthlyBudget == 0) {
        System.out.println("Monthly budget is not set.");
        return;

    }
    
    double percSpend = (expense/monthlyBudget)*100;
    
    if (percSpend>=80 && percSpend<100) {
        System.out.println("WARNING: You have used " + percSpend + "% of your budget!");
    }
    else if (percSpend>100){
        System.out.println("ALERT: You have exceeded your budget!");
    }
    else if (percSpend == 100 ){
        System.out.println("Budget exhausted");
    }
    else {
        System.out.println("Budget under control");
    }
}
}
 
