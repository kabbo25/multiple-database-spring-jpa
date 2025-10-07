package spring.in.action.springbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import spring.in.action.springbean.entity.Product;
import spring.in.action.springbean.repository.ProductRepository;

@SpringBootApplication
public class SpringBeanApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    public static void main(String[] args) {

        SpringApplication.run(SpringBeanApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Product product = new Product(2L, "kabbo",2333);
        productRepository.save(product);
    }
}
