package csd214.app.controllers;

import csd214.app.entities.ProductEntity;
import csd214.app.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    private final ProductRepository productRepository;

    public InventoryController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public String getFullInventory(Model model) {
        List<ProductEntity> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "inventory";
    }

    @GetMapping("/search")
    public String searchProducts(@RequestParam String name, Model model) {
        List<ProductEntity> products = productRepository.findByNameContainingIgnoreCase(name);
        model.addAttribute("products", products);
        return "inventory";
    }
}