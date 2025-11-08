public class Cylinder {
    double height = 1.0;
    double radius;
    String color;
    double Volume;


    public Cylinder(double radius){
        this.radius = radius;
    }
    public Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }
    public Cylinder(double radius, double height, String color){
        this.radius = radius;
        this.height = height;
        this.color = color;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return Volume;
    }
}
