public class Mypoint {
    int x;
    int y;

    public Mypoint(){}
    public Mypoint(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
    public int[] getxy(){
        return new int[]{x, y};
    }
    public void setxy(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Mypoint{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
    public double distance(Mypoint another){
        int xDiff = this.x - another.getX();
        int yDiff = this.y - another.getY();
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }
    public double distance(int i, int i1) {
        return distance(0, 0);
    }
}
