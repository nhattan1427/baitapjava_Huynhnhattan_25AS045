class Main{
    public static void main(String[] args){
        Point t1 = new Point(14f, 21f);
        System.out.println(t1);
        MovablePoint t2 = new MovablePoint(19f, 10f);
        System.out.println(t2);
        System.out.println("MovablePoint sau move 1: " + t2.move());
        System.out.println("MovablePoint sau move 2: " + t2.move());
        t2.setSpeed(20f, 25f);
        System.out.println("Tốc độ mới: ");
        System.out.println("MovablePoint sau move 3: " + t2.move());
    }
}
