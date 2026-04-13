import java.util.*;

class AccountSetup {
    String owner;
    int balance;
    String type;

    // Constructor with parameters
    public AccountSetup(String owner, int balance, String type) {
        this.owner = owner;
        this.balance = balance;
        this.type = type;
    }

    // Default constructor for user input
    public AccountSetup() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER OWNER NAME, YOUR BALANCE AND TYPE OF ACCOUNT");
        this.owner = sc.nextLine();
        this.balance = sc.nextInt();
        sc.nextLine(); // consume newline
        this.type = sc.nextLine();
    }
}

class AccountViewer {
    public AccountViewer(AccountSetup obj) {
        display(obj);
    }

    void display(AccountSetup obj) {
        System.out.println("Owner : " + obj.owner +
                           " Balance : " + obj.balance +
                           " Type : " + obj.type);
    }
}

class DepositTracker {
    public DepositTracker() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of deposits");
        int a = sc.nextInt();
        int deposits[] = new int[a];

        for (int i = 0; i < a; i++) {
            deposits[i] = sc.nextInt();
        }
        getTotalDeposits(deposits);
    }

    void getTotalDeposits(int deposits[]) {
        int sum = 0;
        for (int val : deposits) {
            sum += val;
        }
        System.out.println("Total Deposits : " + sum);
    }
}

class OverdraftChecker {
    public OverdraftChecker() {
        checkSufficient();
    }

    void checkSufficient() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter withdrawals count");
        int withdrawals = sc.nextInt();
        System.out.println("Enter minimum balance");
        int minBalance = sc.nextInt();

        int insufficientCount = 0;
        for (int j = 0; j < withdrawals; j++) {
            System.out.println("Enter balance");
            int balance = sc.nextInt();
            if (balance >= minBalance) {
                System.out.println("True");
            } else {
                System.out.println("False");
                insufficientCount++;
            }
        }
        System.out.println("No. of times insufficient balance check: " + insufficientCount);
    }
}

class AccountTypeDesk {
    public AccountTypeDesk() {
        checkType();
    }

    void checkType() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total number of allowed types");
        int b = sc.nextInt();
        sc.nextLine(); // consume newline

        String allowedTypes[] = new String[b];
        for (int i = 0; i < b; i++) {
            allowedTypes[i] = sc.nextLine();
        }

        System.out.println("Enter account type");
        String accountType = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < b; i++) {
            if (accountType.equals(allowedTypes[i])) {
                found = true;
                break;
            }
        }

        if (found)
            System.out.println("Access granted");
        else
            System.out.println("Access not granted");
    }
}

class BankSummary {
    public BankSummary() {
        new OverdraftChecker();
        new DepositTracker();
        System.out.println("Bank Summary Generated");
    }
}

public class Account1 {
    public static void main(String args[]) {
        AccountSetup account = new AccountSetup(); // single prompt for account details
        new AccountViewer(account);
        new DepositTracker();
        new OverdraftChecker();
        new AccountTypeDesk();
        new BankSummary();
    }
}
