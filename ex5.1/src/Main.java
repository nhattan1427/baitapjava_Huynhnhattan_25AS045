public class Main {
    public static void main(String[] args) {
        System.out.println(" Kiểm thử Lớp Point: ");
        Point t1 = new Point(9, 10);
        System.out.println("Điểm p1: " + t1);

        t1.setX(8);
        System.out.println("t1 sau khi setX: " + t1);
        System.out.println("getX() của t1: " + t1.getX());

        System.out.println("\nKiểm thử Lớp LineSub: ");
        LineSub line1 = new LineSub(10, 20, 30, 40);
        System.out.println("Đường thẳng line1: " + line1);
        System.out.printf("Chiều dài line1: %.2f\n", line1.getLength());

        System.out.println("Tọa độ bắt đầu: " + line1.getX());
        System.out.println("Tọa độ kết thúc: " + line1.getEndX());

        System.out.println("\nKiểm tra Getters/Setters: ");

        line1.setBeginX(15);
        line1.setY(25);

        line1.getEndPoint().setX(35);
        line1.setEndY(45);

        System.out.println("Line1 sau khi thay đổi: " + line1);
        System.out.printf("Chiều dài mới: %.2f\n", line1.getLength());

        Point begin = new Point(-1, -1);
        Point end = new Point(2, 3);
        LineSub line2 = new LineSub(begin, end);
        System.out.println("\nĐường thẳng line2: " + line2);
        System.out.printf("Chiều dài line2: %.2f\n", line2.getLength());

        line2.setEndPoint(new Point(0, 0));
        System.out.println("\nLine2 sau khi setEndPoint: " + line2);
        System.out.printf("Chiều dài mới: %.2f\n", line2.getLength());
    }
}