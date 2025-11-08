public class MyComplex {
    // Thuộc tính riêng tư
    private double real = 0.0;
    private double imag = 0.0;

    public MyComplex() {
    }

    public MyComplex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public double getReal() {
        return real;
    }

    public double getImag() {
        return imag;
    }

    public void setReal(double real) {
        this.real = real;
    }

    public void setImag(double imag) {
        this.imag = imag;
    }

    public void setValue(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public boolean isReal() {
        return imag == 0.0;
    }

    public boolean isImaginary() {
        return real == 0.0;
    }

    public double magnitude() {
        return Math.sqrt(real * real + imag * imag);
    }

    public MyComplex addInto(MyComplex right) {
        this.real += right.real;
        this.imag += right.imag;
        return this; // Trả về instance này
    }

    public MyComplex addNew(MyComplex right) {
        return new MyComplex(this.real + right.real, this.imag + right.imag);
    }

    public boolean equals(double real, double imag) {
        // Có thể thêm một epsilon (sai số nhỏ) để so sánh các giá trị double,
        // nhưng ở đây ta dùng so sánh trực tiếp như yêu cầu cơ bản.
        return this.real == real && this.imag == imag;
    }

    public boolean equals(MyComplex another) {
        if (another == null) {
            return false;
        }
        return this.real == another.getReal() && this.imag == another.getImag();
    }

    @Override
    public String toString() {
        if (imag >= 0) {
            return real + "+" + imag + "i";
        } else {
            return real + "" + imag + "i";
        }
    }
}