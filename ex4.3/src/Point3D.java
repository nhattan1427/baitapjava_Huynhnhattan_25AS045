public class Point3D {
    float z;

    public Point3D(float x, float y, float z){
        super();
        this.z = z;
    }
    public Point3D(){}

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }
    public void setXYZ(float x, float y, float z){
        this.z = z;
    }
    public float getXYZ(){
        return getXYZ();
    }

    @Override
    public String toString() {
        return "Point3D{" +
                "z=" + z +
                '}';
    }
}
