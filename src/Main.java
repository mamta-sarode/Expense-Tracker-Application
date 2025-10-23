import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		ExpenseManager manager = new ExpenseManager();
		Scanner sc = new Scanner(System.in);
		
		
		while (true) {
			System.out.println("\n===== Expense Tacker ======");
			System.out.println("1.Add Transaction");
			System.out.println("2. View Transactions");
			System.out.println("3.Show Summary");
			System.out.println("4.Exit");
			System.out.println("Choose: ");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch (choice) {
			case 1:
				System.out.print("Enter description: ");
				String desc = sc.nextLine();
				System.out.print("Enter amount: ");
				double amt = sc.nextDouble();
				sc.nextLine();
				System.out.print("Type (income/expense):n");
				String type = sc.nextLine();
				manager.addExpense(new Expense(desc,amt, type));
				System.out.println("Transaction added!");
				break;
				
			case 2:
			manager.viewExpenses();
			break;
			
			case 3:
			manager.showSummary();
			break;
			
			case 4:
			System.out.println("Goodbye!");
			sc.close();
			return;
			
			default:
				System.out.println("Invalid choice!");
			}
		}
	}

}
