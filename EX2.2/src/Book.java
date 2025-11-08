import java.util.concurrent.atomic.AtomicStampedReference;

public class Book {
    String name;
    Author authors;
    int qty = 0;
    double price;
    String authorNames;

    public Book(Author authors){
        this.authors = authors;
    }
    public Book(String name, Author authors, double price){
        this.name = name;
        this.authors = authors;
        this.qty = qty;
    }
    public Book(String name, Author authors, double price, int qty){
        this.name = name;
        this.authors = authors;
        this.price = price;
        this.qty = qty;
    }
    public String getName(){
        return name;
    }
    public Author getAuthors(){
        return authors;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getQty(){
        return qty;
    }
    public void setQty(int qty){
        this.qty = qty;
    }
    public String getAuthorNames() {
        return authorNames;
    }


    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", authors=" + authors +
                ", qty=" + qty +
                ", price=" + price +
                '}';
    }
}
