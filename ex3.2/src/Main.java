public class Main {
    public static void main(String[] args) {
        MyPolynomial p1 = new MyPolynomial(5.0, 1.0, 0.0, 3.0);
        MyPolynomial p2 = new MyPolynomial(-6.0, 4.0, 2.0);
        System.out.println("====== (Multimodal information) ======");
        System.out.println("P1(x): " + p1);
        System.out.println("Bậc của P1: " + p1.getDegree());
        System.out.println("P2(x): " + p2);
        System.out.println("Bậc của P2: " + p2.getDegree());
        System.out.println("\n====== (EVALUATE) ======");
        double x_val = 2.0;
        System.out.println("P1(x) tại x=" + x_val + ": " + p1.evaluate(x_val));
        System.out.println("P2(x) tại x=" + x_val + ": " + p2.evaluate(x_val));
        System.out.println("\n====== (ADD) ======");
        MyPolynomial pSum = p1.add(p2);
        System.out.println("P1(x) + P2(x) = P_sum(x): " + pSum);
        System.out.println("\n====== (MULTIPLY) ======");
        MyPolynomial pProduct = p1.multiply(p2);
        System.out.println("P1(x) * P2(x) = P_prod(x): " + pProduct);
    }
}
