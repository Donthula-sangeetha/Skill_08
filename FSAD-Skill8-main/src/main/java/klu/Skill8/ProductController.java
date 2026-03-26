package klu.Skill8;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // Add product (for testing)
    @PostMapping
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // Get all products
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // a) Category-based search (Derived query)
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // b) Price filter (Derived query)
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam Double min,
                                       @RequestParam Double max) {
        return repo.findByPriceBetween(min, max);
    }

    // c) Sorted by price (JPQL)
    @GetMapping("/sorted")
    public List<Product> getSorted() {
        return repo.getProductsSortedByPrice();
    }

    // d) Expensive products (JPQL)
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensive(@PathVariable Double price) {
        return repo.getExpensiveProducts(price);
    }
}