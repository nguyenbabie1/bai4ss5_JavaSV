package project.bai4.Controller;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.bai4.Enity.Product;
import project.bai4.Repository.ProductRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET all
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {

        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {

        Product savedProduct = productRepository.save(product);

        return ResponseEntity.status(201).body(savedProduct);
    }

    // PUT update full product
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody Product updatedProduct) {

        return productRepository.findById(id)
                .map(product -> {

                    product.setName(updatedProduct.getName());
                    product.setPrice(updatedProduct.getPrice());

                    Product savedProduct = productRepository.save(product);

                    return ResponseEntity.ok(savedProduct);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH update partial product
    @PatchMapping("/{id}")
    public ResponseEntity<?> patchProduct(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        return productRepository.findById(id)
                .map(product -> {

                    if (updates.containsKey("name")) {
                        String name = updates.get("name").toString();

                        if (name.trim().isEmpty()) {
                            return ResponseEntity.badRequest().build();
                        }

                        product.setName(name);
                    }

                    if (updates.containsKey("price")) {

                        double price = Double.parseDouble(
                                updates.get("price").toString());

                        if (price <= 0) {
                            return ResponseEntity.badRequest().build();
                        }

                        product.setPrice(price);
                    }

                    Product savedProduct = productRepository.save(product);

                    return ResponseEntity.ok(savedProduct);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE product
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {

        return productRepository.findById(id)
                .map(product -> {

                    productRepository.delete(product);

                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
