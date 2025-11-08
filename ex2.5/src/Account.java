public class Account {
    int id;
    Customer customer;
    double balance;

    public Account(int id, Customer customer, double balance){
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }
    public  Account(int id, Customer customer){
        this.id = id;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", customer=" + customer +
                ", balance=" + balance +
                ", balance=" + balance +
                '}';
    }
    public String getCustomerName(){
        return getCustomerName();
    }
    public Account deposit(double amount) {
        balance = balance + amount;
        return this;
    }
    public Account withdraw(double amount){
        if(balance >= amount){
           balance = balance - amount;
        }else {
            System.out.println("Amount withdrawn exceeds the current balance");
        }
        return this;
    }
}
