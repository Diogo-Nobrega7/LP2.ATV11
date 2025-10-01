import java.util.Locale;

public class FigurasGeometricas {
    private static final double PI = 3.1416;

    public interface Figura {
        double area();
        double perimetro();
        String getNome();
        String getParametros();
    }

    public static class Circulo implements Figura {
        private double raio;

        public Circulo(double raio) {
            this.raio = raio;
        }

        @Override
        public double area() {
            return PI * raio * raio;
        }

        @Override
        public double perimetro() {
            return 2 * PI * raio;
        }

        @Override
        public String getNome() {
            return "Círculo";
        }

        @Override
        public String getParametros() {
            return String.format("Raio: %.2f", raio);
        }
    }

    public static class Retangulo implements Figura {
        private double base;
        private double altura;

        public Retangulo(double base, double altura) {
            this.base = base;
            this.altura = altura;
        }

        @Override
        public double area() {
            return base * altura;
        }

        @Override
        public double perimetro() {
            return 2 * (base + altura);
        }

        @Override
        public String getNome() {
            return "Retângulo";
        }

        @Override
        public String getParametros() {
            return String.format("Base: %.2f, Altura: %.2f", base, altura);
        }
    }

    public static class Quadrado implements Figura {
        private double lado;

        public Quadrado(double lado) {
            this.lado = lado;
        }

        @Override
        public double area() {
            return lado * lado;
        }

        @Override
        public double perimetro() {
            return 4 * lado;
        }

        @Override
        public String getNome() {
            return "Quadrado";
        }

        @Override
        public String getParametros() {
            return String.format("Lado: %.2f", lado);
        }
    }

    public static class Triangulo implements Figura {
        private double base;
        private double altura;
        private double ladoA, ladoB, ladoC;

        public Triangulo(double base, double altura, double ladoA, double ladoB, double ladoC) {
            this.base = base;
            this.altura = altura;
            this.ladoA = ladoA;
            this.ladoB = ladoB;
            this.ladoC = ladoC;
        }

        @Override
        public double area() {
            return (base * altura) / 2;
        }

        @Override
        public double perimetro() {
            return ladoA + ladoB + ladoC;
        }

        @Override
        public String getNome() {
            return "Triângulo";
        }

        @Override
        public String getParametros() {
            return String.format("Base: %.2f, Altura: %.2f, Lados: %.2f, %.2f, %.2f", base, altura, ladoA, ladoB, ladoC);
        }
    }

    public static class Trapezio implements Figura {
        private double baseMaior;
        private double baseMenor;
        private double altura;
        private double lado1, lado2;

        public Trapezio(double baseMaior, double baseMenor, double altura, double lado1, double lado2) {
            this.baseMaior = baseMaior;
            this.baseMenor = baseMenor;
            this.altura = altura;
            this.lado1 = lado1;
            this.lado2 = lado2;
        }

        @Override
        public double area() {
            return ((baseMaior + baseMenor) * altura) / 2;
        }

        @Override
        public double perimetro() {
            return baseMaior + baseMenor + lado1 + lado2;
        }

        @Override
        public String getNome() {
            return "Trapézio";
        }

        @Override
        public String getParametros() {
            return String.format("Base Maior: %.2f, Base Menor: %.2f, Altura: %.2f, Lados: %.2f, %.2f", baseMaior, baseMenor, altura, lado1, lado2);
        }
    }

    public static class Paralelogramo implements Figura {
        private double base;
        private double altura;
        private double lado;

        public Paralelogramo(double base, double altura, double lado) {
            this.base = base;
            this.altura = altura;
            this.lado = lado;
        }

        @Override
        public double area() {
            return base * altura;
        }

        @Override
        public double perimetro() {
            return 2 * (base + lado);
        }

        @Override
        public String getNome() {
            return "Paralelogramo";
        }

        @Override
        public String getParametros() {
            return String.format("Base: %.2f, Altura: %.2f, Lado: %.2f", base, altura, lado);
        }
    }

    public static class Losango implements Figura {
        private double diagonalMaior;
        private double diagonalMenor;
        private double lado;

        public Losango(double diagonalMaior, double diagonalMenor, double lado) {
            this.diagonalMaior = diagonalMaior;
            this.diagonalMenor = diagonalMenor;
            this.lado = lado;
        }

        @Override
        public double area() {
            return (diagonalMaior * diagonalMenor) / 2;
        }

        @Override
        public double perimetro() {
            return 4 * lado;
        }

        @Override
        public String getNome() {
            return "Losango";
        }

        @Override
        public String getParametros() {
            return String.format("Diagonal Maior (D): %.2f, Diagonal Menor (d): %.2f, Lado: %.2f", diagonalMaior, diagonalMenor, lado);
        }
    }

    public static Figura figuraMaiorArea(Figura[] figuras) {
        if (figuras == null || figuras.length == 0) {
            return null;
        }
        
        Figura maiorFigura = figuras[0];
        for (Figura figura : figuras) {
            if (figura.area() > maiorFigura.area()) {
                maiorFigura = figura;
            }
        }
        return maiorFigura;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Figura circulo = new Circulo(5.0);
        Figura retangulo = new Retangulo(10.0, 5.0);
        Figura quadrado = new Quadrado(7.0);
        Figura triangulo = new Triangulo(8.0, 6.0, 10.0, 8.0, 6.0); 
        Figura trapezio = new Trapezio(12.0, 8.0, 5.0, 6.0, 6.0);
        Figura paralelogramo = new Paralelogramo(9.0, 4.0, 5.0);
        Figura losango = new Losango(10.0, 8.0, 5.0);

        Figura[] figuras = {
            circulo,
            retangulo,
            quadrado,
            triangulo,
            trapezio,
            paralelogramo,
            losango
        };

        System.out.println("===== CÁLCULOS DAS FIGURAS GEOMÉTRICAS =====");
        
        for (Figura figura : figuras) {
            System.out.println("----------------------------------------------");
            System.out.printf("FIGURA: %s\n", figura.getNome());
            System.out.printf("PARÂMETROS: %s\n", figura.getParametros());
            System.out.printf("ÁREA: %.4f\n", figura.area());
            System.out.printf("PERÍMETRO: %.4f\n", figura.perimetro());
        }
        System.out.println("----------------------------------------------");

        Figura maiorArea = figuraMaiorArea(figuras);
        
        if (maiorArea != null) {
            System.out.println("\n===== FIGURA DE MAIOR ÁREA =====");
            System.out.printf("FIGURA: %s\n", maiorArea.getNome());
            System.out.printf("ÁREA MÁXIMA: %.4f\n", maiorArea.area());
            System.out.println("================================");
        }
    }
}