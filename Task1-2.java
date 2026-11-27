public class Main {
    public static void main(String[] args) {
        Octagon oct = new Octagon();
        oct.setInnerRadius(7.0);
        
        System.out.printf("Радиус: %.1f\n", oct.getInnerRadius());
        System.out.printf("Площадь: %.2f\n", oct.calculateArea());
        System.out.printf("Периметр: %.2f\n", oct.calculatePerimeter());
    }
}

class Octagon {
    private double innerRadius;

    public double getInnerRadius() { return innerRadius; }
    public void setInnerRadius(double innerRadius) { this.innerRadius = innerRadius; }

    // Площадь правильного восьмиугольника через радиус вписанной окружности
    public double calculateArea() {
        return 8 * Math.pow(innerRadius, 2) * Math.tan(Math.PI / 8);
    }

    // Периметр правильного восьмиугольника через радиус вписанной окружности
    public double calculatePerimeter() {
        return 16 * innerRadius * Math.tan(Math.PI / 8);
    }
}