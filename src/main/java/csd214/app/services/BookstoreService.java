package csd214.app.services;

import csd214.app.entities.ProductEntity;
import csd214.app.entities.SaleLogEntity;
import csd214.app.repositories.ProductRepository;
import csd214.app.repositories.SaleLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookstoreService {
    private final ProductRepository productRepo;
    private final SaleLogRepository logRepo;
    private final DiscountService discountService;

    public BookstoreService(ProductRepository productRepo,
                            SaleLogRepository logRepo,
                            DiscountService discountService) {
        this.productRepo = productRepo;
        this.logRepo = logRepo;
        this.discountService = discountService;
    }

    @Transactional
    public void performSale(Long id) {
        ProductEntity item = productRepo.findById(id).orElse(null);

        if (item != null) {
            logRepo.save(new SaleLogEntity(item.getProductId(), item.getPrice()));
            System.out.println("Sale logged to Audit table.");
            System.out.println("Sold: " + item.getName() + " - $" + item.getPrice());
        } else {
            System.out.println("Product not found with ID: " + id);
        }
    }

    @Transactional
    public void sellWithDiscount(Long id, double percent) {
        ProductEntity item = productRepo.findById(id).orElse(null);

        if (item != null) {
            double originalPrice = item.getPrice();
            double finalPrice = discountService.applyDiscount(originalPrice, percent);

            System.out.println("Original Price: $" + originalPrice);
            System.out.println("Discount: " + percent + "%");
            System.out.println("Final Price: $" + finalPrice);

            logRepo.save(new SaleLogEntity(item.getProductId(), finalPrice));
            System.out.println("Discounted sale logged to Audit table.");
            System.out.println("Sold: " + item.getName() + " - $" + finalPrice);
        } else {
            System.out.println("Product not found with ID: " + id);
        }
    }

    public void searchByMaxPrice(double maxPrice) {
        List<ProductEntity> results = productRepo.findByPriceLessThan(maxPrice);

        if (results.isEmpty()) {
            System.out.println("No products found under $" + maxPrice);
        } else {
            System.out.println("\nProducts under $" + maxPrice + ":");
            for (ProductEntity p : results) {
                System.out.println("ID: " + p.getId() + " | " + p.getName() + " | $" + p.getPrice());
            }
        }
    }

    public void searchByName(String text) {
        List<ProductEntity> results = productRepo.findByNameContainingIgnoreCase(text);

        if (results.isEmpty()) {
            System.out.println("No products found containing: " + text);
        } else {
            System.out.println("\nProducts containing '" + text + "':");
            for (ProductEntity p : results) {
                System.out.println("ID: " + p.getId() + " | " + p.getName() + " | $" + p.getPrice());
            }
        }
    }

    public void listAllProducts() {
        List<ProductEntity> products = productRepo.findAll();

        if (products.isEmpty()) {
            System.out.println("No products found in database.");
        } else {
            System.out.println("\n--- All Products ---");
            System.out.println("Total count: " + products.size());
            for (ProductEntity p : products) {
                System.out.println("ID: " + p.getId() + " | " + p.getName() + " | $" + p.getPrice());
            }
        }
    }

    public void findById(Long id) {
        ProductEntity item = productRepo.findById(id).orElse(null);

        if (item != null) {
            System.out.println("Found: ID: " + item.getId() + " | " + item.getName() + " | $" + item.getPrice());
        } else {
            System.out.println("Product not found with ID: " + id);
        }
    }

    public void addProduct(ProductEntity product) {
        ProductEntity saved = productRepo.save(product);
        System.out.println("Product saved with ID: " + saved.getId());
    }

    public void deleteProduct(Long id) {
        if (productRepo.existsById(id)) {
            productRepo.deleteById(id);
            System.out.println("Product deleted with ID: " + id);
        } else {
            System.out.println("Product not found with ID: " + id);
        }
    }
}