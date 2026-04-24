package thiagosbarros.com.goodhamburguer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.com.goodhamburguer.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
