package kr.ac.kopo.youngseo.shoppingmall.controller;

import kr.ac.kopo.youngseo.shoppingmall.dto.Product;
import kr.ac.kopo.youngseo.shoppingmall.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/list")
    public String list(@RequestParam(value = "category", required = false) String category,
                       @RequestParam(value = "sub", required = false) String sub,
                       Model model) {

        List<Product> products;

        if (category != null && !category.isBlank()) {
            products = productService.getProductsByCategory(category);
            model.addAttribute("category", category);
        } else {
            products = productService.getAllProducts();
            model.addAttribute("category", "ALL");
        }

        model.addAttribute("products", products);
        model.addAttribute("sub", sub);
        return "product/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "product/detail";
    }
}