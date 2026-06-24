package br.com.petfriends.dominio;

import br.com.petfriends.domain.entity.Entrega;
import br.com.petfriends.domain.valueobject.Endereco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaTest {

    private Endereco endereco;

    @BeforeEach
    void configurar() {
        endereco = new Endereco("Rua das Flores", "100", null, "São Paulo", "SP", "01310100");
    }

    @Test
    void deveCriarEntregaComStatusEstreviado() {
        Entrega entrega = new Entrega("PED-001", endereco);
        assertEquals(Entrega.StatusEntrega.ESTREVIADO, entrega.getStatus());
    }

    @Test
    void deveIniciarTransitoComSucesso() {
        Entrega entrega = new Entrega("PED-001", endereco);
        entrega.iniciarTransito();
        assertEquals(Entrega.StatusEntrega.EM_TRANSITO, entrega.getStatus());
        assertNotNull(entrega.getDataDespacho());
    }

    @Test
    void deveConfirmarEntregaComSucesso() {
        Entrega entrega = new Entrega("PED-001", endereco);
        entrega.iniciarTransito();
        entrega.confirmarEntrega();
        assertEquals(Entrega.StatusEntrega.ENTREGUE, entrega.getStatus());
        assertNotNull(entrega.getDataEntrega());
    }

    @Test
    void deveRegistrarDevolucaoComSucesso() {
        Entrega entrega = new Entrega("PED-001", endereco);
        entrega.iniciarTransito();
        entrega.devolver();
        assertEquals(Entrega.StatusEntrega.DEVOLVIDO, entrega.getStatus());
    }

    @Test
    void deveLancarExcecaoParaCepInvalido() {
        assertThrows(IllegalArgumentException.class, () ->
                new Endereco("Rua X", "1", null, "São Paulo", "SP", "invalido"));
    }
}
