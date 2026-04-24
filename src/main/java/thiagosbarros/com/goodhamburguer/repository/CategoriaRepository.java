package thiagosbarros.com.goodhamburguer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import thiagosbarros.com.goodhamburguer.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
