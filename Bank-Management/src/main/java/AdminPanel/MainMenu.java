package AdminPanel;

import java.util.Scanner;

import EntityClassWithCRUD.AccountCRUD;
import EntityClassWithCRUD.BankCRUD;
import EntityClassWithCRUD.BranchCRUD;
import EntityClassWithCRUD.CustomerCRUD;
import EntityClassWithCRUD.LoanCRUD;

public class MainMenu {

	 static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) 
	    {
	        while(true)
	        {
	            System.out.println("\n___BANKING SYSTEM___");
	            System.out.println("1.Manage Banks");
	            System.out.println("2.Manage Branches");
	            System.out.println("3.Manage Customers");
	            System.out.println("4.Manage Accounts");
	            System.out.println("5.Manage Loans");
	            System.out.println("6. Exit");

	            int choice = sc.nextInt();

	            switch(choice)
	            {
	                case 1:
	                    bankMenu();
	                    break;
	                case 2:
	                    branchMenu();
	                    break;
	                case 3:
	                    customerMenu();
	                    break;
	                case 4:
	                    accountMenu();
	                    break;
	                case 5:
	                    loanMenu();
	                    break;
	                case 6:
	                    System.exit(0);
	                default:
	                    System.out.println("Wrong choice");
	            }
	        }
	    }

	    // ____________ BANK:
	    static void bankMenu()
	    {
	        BankCRUD b = new BankCRUD();

	        while(true)
	        {
	            System.out.println("\n__BANK MENU__");
	            System.out.println("1.create new Bank");
	            System.out.println("2.View all banks");
	            System.out.println("3.Update bank details");
	            System.out.println("4.Delete bank");
	            System.out.println("5.Back to main menu");

	            int ch = sc.nextInt();

	            switch(ch)
	            {
	                case 1:
	                    b.insert();
	                    break;
	                case 2:
	                    b.view();
	                    break;
	                case 3:
	                    b.update();
	                    break;
	                case 4:
	                    b.delete();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid");
	            }
	        }
	    }

	    //________ BRANCH:
	    static void branchMenu()
	    {
	        BranchCRUD b = new BranchCRUD();

	        while(true)
	        {
	            System.out.println("\n__BRANCH MENU__");
	            System.out.println("1.Create new Branch");
	            System.out.println("2.View branch");
	            System.out.println("3.Update branch details");
	            System.out.println("4.Delete branch");
	            System.out.println("5.Back to main menu");

	            int ch = sc.nextInt();

	            switch(ch)
	            {
	                case 1:
	                    b.insert();
	                    break;
	                case 2:
	                    b.view();
	                    break;
	                case 3:
	                    b.update();
	                    break;
	                case 4:
	                    b.delete();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid");
	            }
	        }
	    }
	    //___________CUSTOMER:
	    static void customerMenu()
	    {
	        CustomerCRUD c = new CustomerCRUD();

	        while(true)
	        {
	            System.out.println("\n__CUSTOMER MENU__");
	            System.out.println("1.Insert new customer");
	            System.out.println("2.View all customers");
	            System.out.println("3.Update customer details");
	            System.out.println("4.Delete customer");
	            System.out.println("5.Back to main menu");

	            int ch = sc.nextInt();

	            switch(ch)
	            {
	                case 1:
	                    c.insert();
	                    break;
	                case 2:
	                    c.view();
	                    break;
	                case 3:
	                    c.update();
	                    break;
	                case 4:
	                    c.delete();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid");
	            }
	        }
	    }

	    //____________ACCOUNT:
	    static void accountMenu()
	    {
	        AccountCRUD a = new AccountCRUD();

	        while(true)
	        {
	            System.out.println("\n__ACCOUNT MENU__");
	            System.out.println("1.create new Account");
	            System.out.println("2.View all account");
	            System.out.println("3.Update Account details");
	            System.out.println("4.Delete account");
	            System.out.println("5.Back to main menu");

	            int ch = sc.nextInt();

	            switch(ch)
	            {
	                case 1:
	                    a.insert();
	                    break;
	                case 2:
	                    a.view();
	                    break;
	                case 3:
	                    a.update();
	                    break;
	                case 4:
	                    a.delete();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid");
	            }
	        }
	    }

	   
	    static void loanMenu()
	    {
	        LoanCRUD l = new LoanCRUD();

	        while(true)
	        {
	            System.out.println("\n__LOAN MENU__");
	            System.out.println("1.create new loan");
	            System.out.println("2.View all loan");
	            System.out.println("3.Update loan details");
	            System.out.println("4.Delete loan");
	            System.out.println("5.Back to main menu");

	            int ch = sc.nextInt();

	            switch(ch)
	            {
	                case 1:
	                    l.insert();
	                    break;
	                case 2:
	                    l.view();
	                    break;
	                case 3:
	                    l.update();
	                    break;
	                case 4:
	                    l.delete();
	                    break;
	                case 5:
	                    return;
	                default:
	                    System.out.println("Invalid option");
	            }
	        }
	    }
}
