public class Ball {
    float x;
    float y;
    int radius;
    float xDealta;
    float yDealta;

    public Ball(float x, float y, int radius, float xDealta, float yDealta){
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.xDealta = xDealta;
        this.yDealta = yDealta;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public float getxDealta() {
        return xDealta;
    }

    public void setxDealta(float xDealta) {
        this.xDealta = xDealta;
    }

    public float getyDealta() {
        return yDealta;
    }

    public void setyDealta(float yDealta) {
        this.yDealta = yDealta;
    }
    public void move(){
        this.x += this.xDealta;
        this.y += this.yDealta;
    }
    public void reflectHorizontal(){
        xDealta = -xDealta;
    }
    public void reflectVertical(){
        yDealta = -yDealta;
    }

    @Override
    public String toString() {
        return "Ball{" +
                "x=" + x +
                ", y=" + y +
                ", radius=" + radius +
                ", xDealta=" + xDealta +
                ", yDealta=" + yDealta +
                '}';
    }
}
