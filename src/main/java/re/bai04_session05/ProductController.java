package re.bai04_session05;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private ProductService productService;

    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {

        Product product = productService.getById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> create(
            @Valid @RequestBody Product product
    ) {
        return ResponseEntity.ok(
                productService.create(product)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product
    ) {

        Product existing = productService.getById(id);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        product.setId(id);

        Product updated = productService.create(product);

        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        Product product = productService.getById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        if (updates.containsKey("name")) {
            product.setName((String) updates.get("name"));
        }

        if (updates.containsKey("price")) {
            product.setPrice(
                    Double.parseDouble(updates.get("price").toString())
            );
        }

        Product updated = productService.create(product);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        Product product = productService.getById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        productService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
