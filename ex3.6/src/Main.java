class Main{
    public static void main(String[] args){
        Ball T1 = new Ball(14, 21, 78, 25, 30);
        System.out.println(T1);
        T1.move();
        System.out.println("Sau khi move lần 1 (x += xDealta, y += yDealta: ");
        System.out.println(T1);
        T1.move();
        System.out.println("Sau khi move lần 2:");
        System.out.println(T1);
        T1.reflectHorizontal();
        System.out.println("Sau khi reflectHorizontal (xDealta = -xDealta): ");
        System.out.println(T1);
        T1.reflectVertical();
        System.out.println("Sau khi reflectVertical (yDealta = -yDealta): ");
        System.out.println(T1);
        T1.move();
        System.out.println("Sau khi move lần 3 (di chuyển theo hướng mới: ");
        System.out.println(T1);
        T1.setX(140f);
        T1.setyDealta(21f);
        System.out.println("Sau khi setXDealta và setyDealta: ");
        System.out.println(T1);
    }
}