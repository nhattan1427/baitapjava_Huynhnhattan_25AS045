public class Main {
    public static void main(String[] args) {
        MyTime t1 = new MyTime(14, 1, 9);
        System.out.println("Thời gian ban đầu (t1): " + t1);
        MyTime t2 = new MyTime();
        System.out.println("Thời gian mặc định (t2): " + t2);
        t2.setHour(23);
        t2.setMinute(59);
        t2.setSecond(58);
        System.out.println("Thời gian t2 sau khi set: " + t2);
        System.out.println("Giờ của t2: " + t2.getHour());
        t2.nextSecond();
        System.out.println("t2.nextSecond() (23:59:59): " + t2);
        t2.nextSecond();
        System.out.println("t2.nextSecond() (tràn giờ): " + t2);
        t2.nextMinute();
        System.out.println("t2.nextMinute(): " + t2);
        t2.previousSecond();
        System.out.println("t2.previousSecond(): " + t2);
        t2.previousSecond();
        System.out.println("t2.previousSecond() (mượn giờ): " + t2);
        t2.previousMinute();
        t2.previousHour();
        System.out.println("t2.previousHour(): " + t2);
    }
}