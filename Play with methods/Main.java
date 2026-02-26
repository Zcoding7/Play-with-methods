class Account {
    String username;

    Account(String username) {
        this.username = username;
    }

    void accessLevel() {
        System.out.println("Basic access for " + username);
    }
}

class AdminAccount extends Account {
    AdminAccount(String username) {
        super(username);
    }

    @Override
    void accessLevel() {
        System.out.println("Admin access for " + username);
    }
}

public class Main {
    public static void main(String[] args) {
        Account a1 = new Account("Gee#67");
        AdminAccount a2 = new AdminAccount("Gee#67");

        a1.accessLevel();
        a2.accessLevel();
    }
}