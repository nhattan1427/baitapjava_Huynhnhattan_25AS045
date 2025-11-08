import java.lang.Math;
public class Player {
    int number;
    float x;
    float y;
    float z = 0.0f;
    public Player(int number, float x, float y) {
        this.number = number;
        this.x = x;
        this.y = y;
    }
    public void move(float xDisp, float yDisp) {
        this.x += xDisp;
        this.y += yDisp;
        System.out.printf("Player %d moved to (%.2f, %.2f)\n", number, x, y);
    }
    public void jump(float zDisp) {
        this.z += zDisp;
        System.out.printf("Player %d jumped. New Z: %.2f\n", number, z);
    }
    public boolean near(Ball ball) {
        double dx = this.x - ball.getX();
        double dy = this.y - ball.getY();
        double dz = this.z - ball.getZ();

        double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);

        System.out.printf("  [Near Check] Distance to ball: %.2f\n", distance);
        return distance < 8.0;
    }

    public void kick(Ball ball) {
        if (near(ball)) {
            System.out.println("Player " + number + " **KICKED** the ball!");
            float kickX = this.x + 5.0f;
            float kickY = this.y + 5.0f;
            float kickZ = 15.0f;
            ball.setXYZ(kickX, kickY, kickZ);
            System.out.println("  Ball new position: " + ball.toString());
        } else {
            System.out.println("Player " + number + " missed! Ball is too far.");
        }
    }

    public String getPosition() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}