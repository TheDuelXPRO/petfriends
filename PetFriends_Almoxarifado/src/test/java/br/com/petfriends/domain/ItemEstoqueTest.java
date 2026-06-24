package br.com.petfriends.dominio;

import br.com.petfriends.domain.entity.ItemEstoque;
import br.com.petfriends.domain.valueobject.Quantidade;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemEstoqueTest {

    @Test
    void deveCriarItemEstoqueComSucesso() {
        ItemEstoque item = new ItemEstoque("PROD-001", new Quantidade(100), "A-01");
        assertEquals("PROD-001", item.getProdutoId());
        assertEquals(100, item.getQuantidade().getValor());
    }

    @Test
    void deveReservarQuantidadeComSucesso() {
        ItemEstoque item = new ItemEstoque("PROD-001", new Quantidade(100), "A-01");
        item.reservar(30);
        assertEquals(70, item.getQuantidade().getValor());
    }

    @Test
    void deveLancarExcecaoQuandoEstoqueInsuficiente() {
        ItemEstoque item = new ItemEstoque("PROD-001", new Quantidade(10), "A-01");
        assertThrows(IllegalStateException.class, () -> item.reservar(20));
    }

    @Test
    void deveReporQuantidadeComSucesso() {
        ItemEstoque item = new ItemEstoque("PROD-001", new Quantidade(50), "A-01");
        item.repor(25);
        assertEquals(75, item.getQuantidade().getValor());
    }

    @Test
    void deveLancarExcecaoParaQuantidadeNegativa() {
        assertThrows(IllegalArgumentException.class, () -> new Quantidade(-1));
    }
}
