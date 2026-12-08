package dio.budgeting.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    private final Category categoria = Category.values()[0];

    @Test
    void deveCriarTransacaoValida() {
        var transacao = new Transaction("Almoço", 2500, categoria);
        assertEquals(2500, transacao.getAmount());
    }

    @Test
    void deveRejeitarValorZeroOuNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço", 0, categoria));
        assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço", -10, categoria));
    }

    @Test
    void deveRejeitarDescricaoEmBranco() {
        assertThrows(IllegalArgumentException.class, () -> new Transaction("  ", 100, categoria));
    }

    @Test
    void deveRejeitarCategoriaNula() {
        assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço", 100, null));
    }
}
