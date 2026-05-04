package cl.duoc.productosBd.repository;

import cl.duoc.productosBd.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ProductoRepository extends JpaRepository<ProductoEntity, Integer> {
}
