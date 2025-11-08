public class Main {
    private static Object t1;

    public static void main(String[] args) {
        System.out.println("--- Kiểm tra Lớp MyTime ---");
        Person t1;
        t1 = new Person(23, 59, 59);
        System.out.println("Ban đầu: " + t1); // 23:59:59
        String address = t1.address;
        System.out.println("nextSecond (Tràn): " + t1);
        String address1 = t1.address;
        System.out.println("previousHour: " + t1);
        System.out.println("\n--- Kiểm tra Hệ thống Kế thừa ---");

        Person p = new Person("Nguyen", "614 PVĐ");
        System.out.println("Person: " + p);
        p.setAddress("456 HTD");
        System.out.println("Person (New Address): " + p);

        Student s = new Student("Tan", "157 TĐN", "Ex4.2", 3, 15000.0);
        System.out.println("Student: " + s);
        s.setYear(4);
        s.setFee(18000.0);
        System.out.println("Student (Updated): " + s);

        Staff f = new Staff("Linh", "212 HFF", "Engineering University", 50000.0);
        System.out.println("Staff: " + f);
        f.setPay(55000.0);
        System.out.println("Staff (Updated): " + f);
    }
}