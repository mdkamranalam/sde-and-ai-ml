package in.mdkamranalam.ecommerce;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import in.mdkamranalam.ecommerce.entities.ProductEntity;
import in.mdkamranalam.ecommerce.repositories.ProductRepository;

@SpringBootTest
public class ProductTests {
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void testProductRepository() {
        List<ProductEntity> productEntities = productRepository.findAll();

        for (var product : productEntities) {
            System.out.println(product);
        }
    }

    @Test
    public void testDerivedQueries() {
        // List<ProductEntity> productEntities = productRepository.findByTitle("Wireless Mouse");

        // List<ProductEntity> productEntities = productRepository.findByTitleLike("%USB%");
        
        // Optional<ProductEntity> productEntity = productRepository.findByTitleAndPrice("Wireless Mouse", BigDecimal.valueOf(799.00));

        Optional<ProductEntity> productEntity = productRepository.findProduct("Wireless Mouse", BigDecimal.valueOf(799.00));
        productEntity.ifPresent(System.out::println);

        // List<ProductEntity> productEntities = productRepository.findByQuantityAndPrice(15, BigDecimal.valueOf(799.00));

        // List<ProductEntity> productEntities = productRepository.findByQuantityGreaterThanAndPriceLessThan(15, BigDecimal.valueOf(799.00));

        // for (var product : productEntities) {
        //     System.out.println(product);
        // }
    }
}
