public class LineSub extends Point {
    private Point endPoint;

    public LineSub(int beginX, int beginY, int endX, int endY) {
        super(beginX, beginY);
        this.endPoint = new Point(endX, endY);
    }

    public LineSub(Point beginPoint, Point endPoint) {
        super(beginPoint.getX(), beginPoint.getY());
        this.endPoint = endPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(Point endPoint) {
        this.endPoint = endPoint;
    }

    public int getEndX() {
        return endPoint.getX();
    }

    public int getEndY() {
        return endPoint.getY();
    }

    public void setEndX(int endX) {
        endPoint.setX(endX);
    }

    public void setEndY(int endY) {
        endPoint.setY(endY);
    }

    public int getBeginX() {
        return super.getX();
    }

    public int getBeginY() {
        return super.getY();
    }

    public void setBeginX(int beginX) {
        super.setX(beginX);
    }

    public void setBeginY(int beginY) {
        super.setY(beginY);
    }

    public double getLength() {
        int deltaX = getEndX() - getBeginX();
        int deltaY = getEndY() - getBeginY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    @Override
    public String toString() {
        return "LineSub[begin=" + super.toString() + ",end=" + endPoint.toString() + "]";
    }
}