public class MyTime {
    int hour = 0;
    int minute = 0;
    int second = 0;

    public MyTime() {
        this(0, 0, 0); // Gọi hàm tạo có tham số
    }
    public MyTime(int hour, int minute, int second) {
        setTime(hour, minute, second);
    }
    public void setTime(int hour, int minute, int second) {
        setHour(hour);
        setMinute(minute);
        setSecond(second);
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }
    public void setHour(int hour) {
        if (hour >= 0 && hour <= 23) {
            this.hour = hour;
        } else {
            System.err.println("Giá trị giờ không hợp lệ: " + hour + ". Đặt về 0.");
            this.hour = 0;
        }
    }
    public void setMinute(int minute) {
        if (minute >= 0 && minute <= 59) {
            this.minute = minute;
        } else {
            System.err.println("Giá trị phút không hợp lệ: " + minute + ". Đặt về 0.");
            this.minute = 0;
        }
    }
    public void setSecond(int second) {
        if (second >= 0 && second <= 59) {
            this.second = second;
        } else {
            System.err.println("Giá trị giây không hợp lệ: " + second + ". Đặt về 0.");
            this.second = 0;
        }
    }
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }
    public MyTime nextSecond() {
        second++;
        if (second == 60) {
            second = 0;
            return nextMinute();
        }
        return this;
    }
    public MyTime nextMinute() {
        minute++;
        if (minute == 60) {
            minute = 0;
            return nextHour();
        }
        return this;
    }
    public MyTime nextHour() {
        hour++;
        if (hour == 24) {
            hour = 0;
        }
        return this;
    }
    public MyTime previousSecond() {
        second--;
        if (second < 0) {
            second = 59;
            return previousMinute();
        }
        return this;
    }

    public MyTime previousMinute() {
        minute--;
        if (minute < 0) {
            minute = 59;
            return previousHour();
        }
        return this;
    }

    public MyTime previousHour() {
        hour--;
        if (hour < 0) {
            hour = 23;
        }
        return this;
    }
}