import java.awt.*;

public class MyCircle {
    MyPoint center;
    int radius;
    private int x;
    private int y;

    public MyCircle(int i, int radius){}
    public MyCircle(int x, int y, int radius){
        this.center = new MyPoint(x, y);
        this.radius = radius;
    }
    public MyCircle(MyPoint center, int radius){
        this.center = center;
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public MyPoint getCenter() {
        return center;
    }

    public void setCenter(MyPoint center) {
        this.center = center;
    }
    public int getCenterX() {
        return center.getX();
    }
    public void setCenterX(int x) {
        center.setX(x);
    }
    public int getCenterY() {
        return center.getY();
    }
    public void setCenterY(int y) {
        center.setY(y);
    }

    @Override
    public String toString() {
        return "MyCircle{" +
                "center=" + center +
                ", radius=" + radius +
                '}';
    }
    public double getArea(){
        return getArea();
    }
    public double getCircumference(){
        return getCircumference();
    }
    public double distance(){
        Component another = null;
        int xDiff = this.x - another.getX();
        int yDiff = this.y - another.getY();
        return distance();
    }

    private int getY() {
        return 0;
    }

    private int getX() {
        return 0;
    }

}
