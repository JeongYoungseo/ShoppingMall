package kr.ac.kopo.youngseo.shoppingmall.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.youngseo.shoppingmall.dto.CartItem;
import kr.ac.kopo.youngseo.shoppingmall.dto.Member;
import kr.ac.kopo.youngseo.shoppingmall.dto.Product;
import kr.ac.kopo.youngseo.shoppingmall.service.CartService;
import kr.ac.kopo.youngseo.shoppingmall.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }
    @GetMapping
    public String cart(HttpSession session, Model model) {
        Member loginMember = (Member) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }
        List<CartItem> cart = cartService.getCart(session);
        int totalPrice = cartService.getTotalPrice(cart);
        model.addAttribute("cart", cart);
        model.addAttribute("totalPrice", totalPrice);
        return "cart";
    }
    @GetMapping("/add/{id}")
    public String add(@PathVariable Long id, HttpSession session) {
        Member loginMember = (Member) session.getAttribute("loginMember");
        if (loginMember == null) {
            return "redirect:/member/login";
        }
        Product product = productService.getProductById(id);
        if (product != null) {
            cartService.addToCart(session, product);
        }
        return "redirect:/cart";
    }
}
