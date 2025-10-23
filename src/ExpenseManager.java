import java.util.ArrayList;

public class ExpenseManager {
	private ArrayList<Expense> expenses = new ArrayList<>();
	
	
	public void addExpense(Expense e) {
		expenses.add(e);
	}
	
	public void viewExpenses() {
		if(expenses.isEmpty()) {
			System.out.println("No transactions yet.");
			return;
		}
		
		for(Expense e: expenses) {
			System.out.println(e);
		}
	}
	
	public void showSummary() {
		double income = 0,expense = 0
				for(Expense e ; expenses) {
					if(e.getType().equalsIgnoreCase("income"))
						income += e.getAmount();
					else 
						expense += e.getAmount();
				}
		System.out.println("\nTotal Income: ₹" + income);
		System.out.println("Total Expense: ₹" + expense);
		System.out.println("Current Balance: ₹" + (income - expense));
	}
}
