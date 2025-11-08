public class Main {
    public static void main(String[] args) {
        System.out.println("--- Bắt đầu Kiểm tra Chuyên sâu Class MyDate ---");
        System.out.println("\n[1. Kiểm tra Tính Hợp lệ (isValidDate)]");
        System.out.println("29 Feb 2000 hợp lệ? " + MyDate.isValidDate(2000, 2, 29));
        System.out.println("29 Feb 2001 hợp lệ? " + MyDate.isValidDate(2001, 2, 29));
        System.out.println("31 Apr 2025 hợp lệ? " + MyDate.isValidDate(2025, 4, 31));
        System.out.println("\n[2. Kiểm tra toString() & getDayOfWeek]");
        MyDate d1 = new MyDate(2012, 2, 14);
        System.out.println("d1 (14 Feb 2012): " + d1);
        MyDate d2 = new MyDate(2025, 11, 3);
        System.out.println("d2 (3 Nov 2025): " + d2);
        System.out.println("\n[3. Kiểm tra NextDay]");
        MyDate d3 = new MyDate(2024, 12, 31);
        System.out.println("  NextDay (31 Dec 2024 -> 1 Jan 2025): " + d3.nextDay());
        MyDate d4 = new MyDate(2024, 2, 28);
        System.out.println("  NextDay (28 Feb 2024): " + d4.nextDay());
        System.out.println("  NextDay (29 Feb 2024 -> 1 Mar 2024): " + d4.nextDay());
        System.out.println("\n[4. Kiểm tra PreviousDay]");
        MyDate d5 = new MyDate(2025, 1, 1);
        System.out.println("  PreviousDay (1 Jan 2025 -> 31 Dec 2024): " + d5.previousDay());
        MyDate d6 = new MyDate(2024, 3, 1);
        System.out.println("  PreviousDay (1 Mar 2024 -> 29 Feb 2024): " + d6.previousDay());
        System.out.println("\n[5. Kiểm tra NextYear/PreviousYear]");
        MyDate d7 = new MyDate(2024, 2, 29);
        System.out.println("  NextYear (29 Feb 2024 -> 28 Feb 2025): " + d7.nextYear());
        MyDate d8 = new MyDate(2020, 2, 29);
        System.out.println("  PreviousYear (29 Feb 2020 -> 28 Feb 2019): " + d8.previousDay());
        System.out.println("\n--- Kết thúc Kiểm tra ---");
    }
}
