public class Invoice {
    int id;
    Customer customer;
    double amount;
    int CustomerId;
    double AmountAfterDiscount;

    public Invoice(int id, Customer customer, double amount){
        this.id = id;
        this.customer = customer;
        this.amount = amount;
    }
    public int getId(){
        return id;
    }
    public Customer getCustomer(){
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    public int getCustomerId(){
        return CustomerId = CustomerId;
    }
    public double getAmountAfterDiscount(){
        return AmountAfterDiscount;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", customer=" + customer +
                ", amount=" + amount +
                ", CustomerId=" + CustomerId +
                ", AmountAfterDiscount=" + AmountAfterDiscount +
                '}';
    }
}
