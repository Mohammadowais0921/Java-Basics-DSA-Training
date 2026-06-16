class InSufficientFundsException extends Exception {
    public InSufficientFundsException(String msg) {
        super(msg);
    }

}

class BankExample {
    String name;
    int ibal;

    public BankExample(String name, int inbal) {
        this.name = name;
        this.ibal = inbal;
    }

    public void withdraw(int amount) throws InSufficientFundsException {
        if (amount > ibal) {
            throw new InSufficientFundsException("not");
        }
        System.out.println("Withdraw Success!!");
        ibal -= amount;
        System.out.println("Balnace is:" + ibal);
    }

}

class UserDefinedException {
    public static void main(String[] args) {
        BankExample obj = new BankExample("Owais", 5000);
        try {
            obj.withdraw(6000);
        } catch (InSufficientFundsException e) {
            System.out.println(e);
        } finally {
            System.out.println("Transaction Completed!! Thank you!!");
        }
    }
}