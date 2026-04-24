package thiagosbarros.com.goodhamburguer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.com.goodhamburguer.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
