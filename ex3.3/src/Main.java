import java.math.BigInteger;
public class Main {
    public static void main(String[] args) {
        String numStr1 = "1111111111111111111111111111111111111111111111111111111111111111";
        String numStr2 = "2222222222222222222222222222222222222222222222222222222222222222";
        BigInteger bigInt1 = new BigInteger(numStr1);
        BigInteger bigInt2 = new BigInteger(numStr2);
        System.out.println("====== (BIG INTEGER) ======");
        System.out.println("Số thứ nhất: " + bigInt1);
        System.out.println("Số thứ hai: " + bigInt2);
        BigInteger sum = bigInt1.add(bigInt2);
        System.out.println("\n====== 1. PHÉP CỘNG ======");
        System.out.println("(add):");
        System.out.println(sum);
        BigInteger product = bigInt1.multiply(bigInt2);
        System.out.println("\n====== 2. PHÉP NHÂN ======");
        System.out.println(" (multiply):");
        System.out.println(product);
    }
}