package br.com.petfriends.repository;

import br.com.petfriends.domain.entity.ItemEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ItemEstoqueRepositorio extends JpaRepository<ItemEstoque, Long> {
    Optional<ItemEstoque> findByProdutoId(String produtoId);
    List<ItemEstoque> findByQuantidadeValorLessThan(int limite);
}
