public class Main {
    public static void main(String[] args) {
        // Khởi tạo các số phức
        MyComplex z1 = new MyComplex(3.1, 4.05); // z1 = 3.1 + 4.05i
        MyComplex z2 = new MyComplex(1.5, -2.5);  // z2 = 1.5 - 2.5i
        MyComplex zReal = new MyComplex(5.0, 0.0);
        MyComplex zImag = new MyComplex(0.0, -7.0);

        System.out.println("====== THÔNG TIN BAN ĐẦU ======");
        System.out.println("z1: " + z1);
        System.out.println("z2: " + z2);
        System.out.println("zReal: " + zReal);
        System.out.println("zImag: " + zImag);

        System.out.println("\n====== KIỂM TRA & GETTERS ======");
        System.out.println("Phần thực của z1: " + z1.getReal());
        System.out.println("Phần ảo của z1: " + z1.getImag());
        System.out.println("Độ lớn (magnitude) của z1: " + z1.magnitude());
        System.out.println("zReal là số thực? " + zReal.isReal());
        System.out.println("zImag là số thuần ảo? " + zImag.isImaginary());

        System.out.println("\n====== PHÉP CỘNG ======");

        MyComplex z3 = z1.addNew(z2); // z3 = (3.1+1.5) + (4.05-2.5)i = 4.6 + 1.55i
        System.out.println("z1 + z2 (addNew) = z3: " + z3);
        System.out.println("z1 sau addNew: " + z1); // z1 không đổi

        z1.addInto(z2); // z1 = z1 cũ + z2 = 4.6 + 1.55i
        System.out.println("z1 sau khi addInto(z2): " + z1); // z1 đã thay đổi

        System.out.println("\n====== SO SÁNH ======");
        MyComplex z4 = new MyComplex(4.6, 1.55); // z4 = 4.6 + 1.55i

        System.out.println("z1 equals z4 (đối tượng)? " + z1.equals(z4)); // true

        System.out.println("z1 equals (3.1, 4.05)? " + z1.equals(3.1, 4.05)); // false (vì z1 đã bị thay đổi)
        System.out.println("z1 equals (4.6, 1.55)? " + z1.equals(4.6, 1.55)); // true
    }
}