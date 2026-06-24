package br.com.petfriends.repository;

import br.com.petfriends.domain.entity.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EntregaRepositorio extends JpaRepository<Entrega, Long> {
    Optional<Entrega> findByPedidoId(String pedidoId);
    List<Entrega> findByStatus(Entrega.StatusEntrega status);
}
