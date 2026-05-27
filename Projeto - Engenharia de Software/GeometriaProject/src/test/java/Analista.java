import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Analista {

    private final PGeo p = new PGeo();

    //area_triangulo (cobertura do determinante)

    @Test // determinante > 0
    void areaTriangulo_DetPositivo() {
        double[][] dados = {{0, 0}, {4, 0}, {0, 3}};
        assertEquals(6.0, p.area_triangulo(dados), 0.0001);
    }

    @Test // determinante com valores decimais
    void areaTriangulo_Decimais() {
        double[][] dados = {{0, 0}, {1.5, 0}, {0, 3}};
        assertEquals(2.25, p.area_triangulo(dados), 0.0001);
    }

    @Test // determinante == 0
    void areaTriangulo_Degenerado() {
        double[][] linha = {{0, 0}, {1, 1}, {2, 2}};
        assertEquals(0.0, p.area_triangulo(linha), 0.0001);
    }

    @Test // determinante < 0 (ordem invertida)
    void areaTriangulo_OrdemInversa() {
        double[][] horario = {{0, 0}, {0, 3}, {4, 0}};
        double[][] antiHorario = {{0, 0}, {4, 0}, {0, 3}};
        assertEquals(p.area_triangulo(horario), p.area_triangulo(antiHorario));
    }

    // acima_abaixo (cobertura total dos ifs)

    @Test // ramo val > 0
    void acimaAbaixo_PosicaoPositiva() {
        assertEquals(1, p.acima_abaixo(new double[][]{{0, 0}, {4, 0}, {2, 2}}));
    }

    @Test // ramo val < 0
    void acimaAbaixo_PosicaoNegativa() {
        assertEquals(-1, p.acima_abaixo(new double[][]{{0, 0}, {4, 0}, {2, -2}}));
    }

    @Test // ramo val == 0
    void acimaAbaixo_Colinear() {
        assertEquals(0, p.acima_abaixo(new double[][]{{0, 0}, {4, 0}, {2, 0}}));
    }

    @Test // inversão da linha, inverte o sinal
    void acimaAbaixo_InversaoDirecao() {
        double[][] rNormal = {{0, 0}, {4, 0}, {2, 2}};
        double[][] rInvertida = {{4, 0}, {0, 0}, {2, 2}};
        assertEquals(
                p.acima_abaixo(rNormal),
                -p.acima_abaixo(rInvertida)
        );
    }

    //intersecao (todos os ramos lógicos)

    @Test // pos1 != pos2
    void intersecao_Cruzam() {
        double[][] cruzam = {{2, 2}, {2, -2}, {0, 0}, {4, 0}};
        assertTrue(p.intersecao(cruzam));
    }

    @Test // pos1 == pos2
    void intersecao_NaoCruzam() {
        double[][] naoCruzam = {{2, 2}, {2, 1}, {0, 0}, {4, 0}};
        assertFalse(p.intersecao(naoCruzam));
    }

    @Test // pos1 == 0 ou pos2 == 0
    void intersecao_PontaNaLinha() {
        double[][] toca = {{2, 0}, {2, 2}, {0, 0}, {4, 0}};
        assertTrue(p.intersecao(toca));
    }

    // ponto_intersecao (ramos d == 0 / d != 0)

    @Test // d != 0
    void pontoIntersecao_Valida() {
        double[][] dados = {{2, 1}, {2, -1}, {0, 0}, {4, 0}};
        double[][] res = p.ponto_intersecao(dados);

        assertEquals(2.0, res[0][0], 0.0001);
        assertEquals(0.0, res[0][1], 0.0001);
    }

    @Test // d == 0 (paralelas)
    void pontoIntersecao_Paralelas() {
        double[][] dados = {{0, 1}, {4, 1}, {0, 0}, {4, 0}};
        assertEquals(0, p.ponto_intersecao(dados).length);
    }

    @Test // d == 0 (coincidentes)
    void pontoIntersecao_LinhasIdenticas() {
        double[][] identicas = {{0, 0}, {4, 4}, {1, 1}, {2, 2}};
        assertEquals(0, p.ponto_intersecao(identicas).length);
    }

    @Test // d muito pequeno
    void pontoIntersecao_QuaseParalelas() {
        double[][] quase = {{0, 0}, {10, 10}, {0, 2}, {10, 11.9}};
        double[][] res = p.ponto_intersecao(quase);
        assertTrue(Math.abs(res[0][0]) > 100);
    }

    //area_P4

    @Test // execução dos dois triangulos internos
    void areaP4_Quadrado() {
        double[][] quadrado = {{0, 0}, {2, 0}, {2, 2}, {0, 2}};
        assertEquals(4.0, p.area_P4(quadrado), 0.0001);
    }

    @Test // forma convexa diferente
    void areaP4_Losango() {
        double[][] losango = {{1, 0}, {2, 1}, {1, 2}, {0, 1}};
        assertEquals(2.0, p.area_P4(losango), 0.0001);
    }
}
