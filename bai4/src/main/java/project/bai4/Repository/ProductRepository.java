package project.bai4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai4.Enity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
