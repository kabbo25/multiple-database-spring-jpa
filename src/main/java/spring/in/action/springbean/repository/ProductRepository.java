package spring.in.action.springbean.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.in.action.springbean.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}