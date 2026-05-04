package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes do Padrão Decorator para a cafeteria.
 */
class CafeDecoratorTest {

    // ── Componente base ────────────────────────────────────────────────

    @Test
    void cafeSimplesTem3Reais() {
        Bebida cafe = new Cafe();
        assertEquals(3.00, cafe.getCusto(), 0.001);
    }

    @Test
    void cafeSimplesTem_descricao_Cafe() {
        Bebida cafe = new Cafe();
        assertEquals("Café", cafe.getDescricao());
    }

    // ── Decorator: Leite ───────────────────────────────────────────────

    @Test
    void cafeComLeiteAdiciona50Centavos() {
        Bebida bebida = new Leite(new Cafe());
        assertEquals(3.50, bebida.getCusto(), 0.001);
    }

    @Test
    void cafeComLeiteTemDescricaoCorreta() {
        Bebida bebida = new Leite(new Cafe());
        assertEquals("Café, Leite", bebida.getDescricao());
    }

    // ── Decorator: Chocolate ───────────────────────────────────────────

    @Test
    void cafeComChocolateAdiciona80Centavos() {
        Bebida bebida = new Chocolate(new Cafe());
        assertEquals(3.80, bebida.getCusto(), 0.001);
    }

    @Test
    void cafeComChocolateTemDescricaoCorreta() {
        Bebida bebida = new Chocolate(new Cafe());
        assertEquals("Café, Chocolate", bebida.getDescricao());
    }

    // ── Decoradores compostos ──────────────────────────────────────────

    @Test
    void cafeComLeiteEChocolateSomaCustosCorreto() {
        // R$ 3,00 + R$ 0,50 + R$ 0,80 = R$ 4,30
        Bebida bebida = new Chocolate(new Leite(new Cafe()));
        assertEquals(4.30, bebida.getCusto(), 0.001);
    }

    @Test
    void cafeComLeiteEChocolateTemDescricaoCompleta() {
        Bebida bebida = new Chocolate(new Leite(new Cafe()));
        assertEquals("Café, Leite, Chocolate", bebida.getDescricao());
    }

    @Test
    void duploLeiteAplicaDecoradorDuasVezes() {
        // Dois leites: R$ 3,00 + R$ 0,50 + R$ 0,50 = R$ 4,00
        Bebida bebida = new Leite(new Leite(new Cafe()));
        assertEquals(4.00, bebida.getCusto(), 0.001);
        assertEquals("Café, Leite, Leite", bebida.getDescricao());
    }

    @Test
    void decoradorNaoAlteraComponenteOriginal() {
        Bebida cafeOriginal = new Cafe();
        Bebida cafeComLeite = new Leite(cafeOriginal);

        // O café original continua inalterado
        assertEquals(3.00, cafeOriginal.getCusto(), 0.001);
        assertEquals("Café", cafeOriginal.getDescricao());

        // O decorado tem o custo somado
        assertEquals(3.50, cafeComLeite.getCusto(), 0.001);
    }
}