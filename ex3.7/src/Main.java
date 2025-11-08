public class Main{
    public static void main(String[] args){
        Ball T1 = new Ball();
        System.out.println(T1);
        Ball soccerBall = new Ball();
        soccerBall.setXYZ(5.0f, 10.0f, 0.0f);
        System.out.println("  Ball GetX/GetY/GetZ: (" + soccerBall.getX() + ", " + soccerBall.getY() + ", " + soccerBall.getZ() + ")");
        Player p10 = new Player(10, 1.0f, 1.0f); 
        Player p5 = new Player(5, 100.0f, 100.0f); 
        System.out.println("\n[2. Player] P10 Position: " + p10.getPosition());
        System.out.println("  P5 Position: " + p5.getPosition());
        System.out.println("\n[3. Move & Jump]");
        p10.move(3.0f, 4.0f); 
        p10.jump(2.5f);
        System.out.println("  P10 New Position: " + p10.getPosition()); 
        System.out.println("\n[4. Gần/Sút (P10)]");
        boolean p10Near = p10.near(soccerBall);  
        System.out.println("  P10 có gần bóng không? " + p10Near);
        p10.kick(soccerBall); 
        System.out.println("\n[5. Gần/Sút (P5)]");
        boolean p5Near = p5.near(soccerBall); 
        System.out.println("  P5 có gần bóng không? " + p5Near);
        p5.kick(soccerBall);
        System.out.println("\n--- Kết thúc Mô phỏng ---");
    }
}
