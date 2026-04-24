package thiagosbarros.com.goodhamburguer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.com.goodhamburguer.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
