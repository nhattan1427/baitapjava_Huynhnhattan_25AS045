public class MyPolynomial {
    private final double[] coeffs;
    public MyPolynomial(double... coeffs) {
        this.coeffs = new double[coeffs.length];
        System.arraycopy(coeffs, 0, this.coeffs, 0, coeffs.length);
    }

    public int getDegree() {
        // Bậc bằng chiều dài mảng - 1
        return coeffs.length - 1;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int degree = getDegree();

        for (int i = degree; i >= 0; i--) {
            double c = coeffs[i];

            if (Math.abs(c) < 1e-9) {
                continue;
            }

            if (sb.length() > 0 && c > 0) {
                sb.append(" + ");
            } else if (c < 0) {
                sb.append(" - ");
                c = Math.abs(c);
            } else if (sb.length() > 0) {
                sb.append(" + ");
            }


            if (i > 0 && Math.abs(c - 1.0) < 1e-9) {
            } else if (i > 0 && Math.abs(c - 1.0) >= 1e-9) {
                sb.append(String.format("%.2f", c)).append("*");
            } else {
                sb.append(String.format("%.2f", c));
            }

            if (i > 1) {
                sb.append("x^").append(i);
            } else if (i == 1) {
                sb.append("x");
            }

        }

        if (sb.length() == 0) {
            return "0.00";
        }

        return sb.toString();
    }

    public double evaluate(double x) {
        double result = 0.0;
        for (int i = getDegree(); i >= 0; i--) {
            result = result * x + coeffs[i];
        }

        return result;
    }

    public MyPolynomial add(MyPolynomial right) {
        int maxDegree = Math.max(this.getDegree(), right.getDegree());
        double[] newCoeffs = new double[maxDegree + 1];

        for (int i = 0; i <= maxDegree; i++) {
            double c1 = (i <= this.getDegree()) ? this.coeffs[i] : 0.0;
            double c2 = (i <= right.getDegree()) ? right.coeffs[i] : 0.0;
            newCoeffs[i] = c1 + c2;
        }

        return new MyPolynomial(newCoeffs);
    }

    public MyPolynomial multiply(MyPolynomial right) {
        int degree1 = this.getDegree();
        int degree2 = right.getDegree();
        int newDegree = degree1 + degree2;
        double[] newCoeffs = new double[newDegree + 1]; // Khởi tạo bằng 0.0

        for (int i = 0; i <= degree1; i++) {
            for (int j = 0; j <= degree2; j++) {
                newCoeffs[i + j] += this.coeffs[i] * right.coeffs[j];
            }
        }

        return new MyPolynomial(newCoeffs);
    }
}