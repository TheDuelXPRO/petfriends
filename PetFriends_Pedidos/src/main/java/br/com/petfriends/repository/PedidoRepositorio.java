package br.com.petfriends.repository;

import br.com.petfriends.domain.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
    Optional<Pedido> findByNumeroPedido(String numeroPedido);
    List<Pedido> findByClienteId(String clienteId);
    List<Pedido> findByStatus(Pedido.StatusPedido status);
}
