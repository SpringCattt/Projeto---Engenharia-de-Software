public class PGeo {

    private double calcularDeterminante(double[][] A) {
        double ax = A[0][0], ay = A[0][1];
        double bx = A[1][0], by = A[1][1];
        double cx = A[2][0], cy = A[2][1];
        return ax * (by - cy) + bx * (cy - ay) + cx * (ay - by);
    }

    public double area_triangulo(double[][] A) {
        double val = calcularDeterminante(A);
        return Math.abs(val) / 2.0;
    }

    public int acima_abaixo(double[][] A) {
        double val = calcularDeterminante(A);
        if (val > 0) return 1;
        if (val < 0) return -1;
        return 0;
    }

    public boolean intersecao(double[][] A) {
        double[][] check1 = {A[2], A[3], A[0]};
        double[][] check2 = {A[2], A[3], A[1]};

        int pos1 = acima_abaixo(check1);
        int pos2 = acima_abaixo(check2);

        if (pos1 == 0 || pos2 == 0) return true;
        return pos1 != pos2;
    }

    public double[][] ponto_intersecao(double[][] A) {
        double x1 = A[0][0];
        double y1 = A[0][1];
        double x2 = A[1][0];
        double y2 = A[1][1];
        double x3 = A[2][0];
        double y3 = A[2][1];
        double x4 = A[3][0];
        double y4 = A[3][1];

        double d = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        if (d == 0) return new double[0][0];

        double pre = (x1 * y2 - y1 * x2);
        double post = (x3 * y4 - y3 * x4);

        double x = (pre * (x3 - x4) - (x1 - x2) * post) / d;
        double y = (pre * (y3 - y4) - (y1 - y2) * post) / d;

        double[][] result = {{x, y}};
        return result;
    }

    public double area_P4(double[][] A) {
        double[][] t1 = {A[0], A[1], A[2]};
        double[][] t2 = {A[0], A[2], A[3]};
        return area_triangulo(t1) + area_triangulo(t2);
    }
}