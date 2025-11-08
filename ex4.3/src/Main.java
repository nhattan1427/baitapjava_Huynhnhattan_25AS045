import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Kiểm tra Lớp MyTime ---");
        Point2D t1 = new Point2D(23, 59, 59);
        System.out.println("T1 Ban đầu: " + t1);
        t1.nextSecond();
        System.out.println("T1 nextSecond (Tràn): " + t1);
        t1.previousHour();
        System.out.println("T1 previousHour: " + t1);
        System.out.println("\n--- Kiểm tra Hệ thống Point2D/Point3D ---");
        Point2D p2 = new Point2D(1.0f, 2.0f, 59);
        System.out.println("P2: " + p2);
        p2.setXY(10.5f, 5.5f);
        System.out.println("P2 sau setXY: " + p2);
        System.out.println("P2 getXY: " + Arrays.toString(p2.getXY()));
        Point3D p3 = new Point3D();
        System.out.println("\nP3 Mặc định: " + p3);
        p3.setXYZ(100.1f, 200.2f, 300.3f);
        System.out.println("P3 sau setXYZ: " + p3);
        p3.setZ(500.0f);
        System.out.println("P3 sau setY: " + p3);

    }
}