import java.util.Calendar;
import java.util.GregorianCalendar;

public class MyDate {
    private int year;
    private int month;
    private int day;
    public static final String[] MONTHS = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };
    public static final String[] DAYS = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
    };
    public static final int[] DAYS_IN_MONTHS = {
            31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static boolean isValidDate(int year, int month, int day) {
        if (year < 1 || year > 9999) return false;
        if (month < 1 || month > 12) return false;

        int maxDays = DAYS_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            maxDays = 29;
        }

        return day >= 1 && day <= maxDays;
    }

    public static int getDayOfWeek(int year, int month, int day) {
        if (!isValidDate(year, month, day)) {
            return -1;
        }
        Calendar cal = new GregorianCalendar(year, month - 1, day);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        int i = dayOfWeek - 1;
        return i;
    }
    public MyDate(int year, int month, int day) {
        setDate(year, month, day);
    }

    public void setDate(int year, int month, int day) {
        if (isValidDate(year, month, day)) {
            this.year = year;
            this.month = month;
            this.day = day;
        } else {
            throw new IllegalArgumentException("Ngày không hợp lệ: " + year + "/" + month + "/" + day);
        }
    }
    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public void setYear(int year) {
        setDate(year, this.month, this.day);
    }

    public void setMonth(int month) {
        setDate(this.year, month, this.day);
    }

    public void setDay(int day) {
        setDate(this.year, this.month, day);
    }

    @Override
    public String toString() {
        int dayOfWeekIndex = getDayOfWeek(this.year, this.month, this.day);
        if (dayOfWeekIndex == -1) {
            return "Invalid Date";
        }

        String dayOfWeekStr = DAYS[dayOfWeekIndex];
        String monthStr = MONTHS[this.month - 1];

        return String.format("%s %d %s %d", dayOfWeekStr, this.day, monthStr, this.year);
    }

    public MyDate nextDay() {
        this.day++;
        int maxDays = DAYS_IN_MONTHS[this.month - 1];
        if (this.month == 2 && isLeapYear(this.year)) {
            maxDays = 29;
        }

        if (this.day > maxDays) {
            this.day = 1;
            nextMonth();
        }
        return this;
    }

    public MyDate nextMonth() {
        this.month++;
        if (this.month > 12) {
            this.month = 1;
            nextYear();
        }
        int maxDays = DAYS_IN_MONTHS[this.month - 1];
        if (this.month == 2 && isLeapYear(this.year)) {
            maxDays = 29;
        }
        if (this.day > maxDays) {
            this.day = maxDays;
        }
        return this;
    }

    public MyDate nextYear() {
        if (this.year < 9999) {
            this.year++;
            if (this.month == 2 && this.day == 29 && !isLeapYear(this.year)) {
                this.day = 28;
            }
        } else {
            throw new IllegalStateException("Năm đã đạt giới hạn tối đa (9999).");
        }
        return this;
    }

    public MyDate previousDay() {
        this.day--;
        if (this.day < 1) {
            previousMonth();
        }
        return this;
    }

    private void previousMonth() {
    }

}