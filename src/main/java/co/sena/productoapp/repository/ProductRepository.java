package co.sena.productoapp.repository;

import co.sena.productoapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para Product.
 * Hereda métodos CRUD listos: save, findAll, findById, deleteById...
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Se pueden añadir consultas personalizadas si es necesario.
}
