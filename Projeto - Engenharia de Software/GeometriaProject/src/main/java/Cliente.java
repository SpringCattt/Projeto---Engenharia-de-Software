import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PGeo pgeo = new PGeo();

        System.out.println("--- Operacao 1: Triangulo (3 pontos) ---");
        double[][] p3 = lerCoordenadas(scanner, 3);

        if (p3 != null) {
            double area = pgeo.area_triangulo(p3);
            System.out.println("Area do triangulo: " + area);

            int loc = pgeo.acima_abaixo(p3);
            String posicao = "na reta";
            if (loc > 0) posicao = "acima/esquerda";
            if (loc < 0) posicao = "abaixo/direita";

            System.out.println("Localizacao do terceiro ponto: " + posicao);
        }

        System.out.println("\n--- Operacao 2: Poligono/Intersecao (4 pontos) ---");
        double[][] p4 = lerCoordenadas(scanner, 4);

        if (p4 != null) {
            double areaP4 = pgeo.area_P4(p4);
            System.out.println("Area do Poligono: " + areaP4);

            double[][] intersecao = pgeo.ponto_intersecao(p4);
            if (intersecao.length > 0) {
                System.out.println("Intersecao em: (" + intersecao[0][0] + ", " + intersecao[0][1] + ")");
            } else {
                System.out.println("Nao existe intersecao (linhas paralelas).");
            }
        }

        scanner.close();
    }

    private static double[][] lerCoordenadas(Scanner s, int qtd) {
        double[][] pontos = new double[qtd][2];
        for (int i = 0; i < qtd; i++) {
            System.out.print("Digite X para o ponto " + (i + 1) + ": ");
            if (!s.hasNextDouble()) return null;
            pontos[i][0] = s.nextDouble();

            System.out.print("Digite Y para o ponto " + (i + 1) + ": ");
            if (!s.hasNextDouble()) return null;
            pontos[i][1] = s.nextDouble();
        }
        return pontos;
    }
}