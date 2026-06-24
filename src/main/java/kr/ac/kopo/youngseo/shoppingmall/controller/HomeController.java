package kr.ac.kopo.youngseo.shoppingmall.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.youngseo.shoppingmall.dto.Member;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/main")
    public String main(HttpSession session, Model model){
        Member loginMember = (Member) session.getAttribute("loginMember");
        model.addAttribute("loginMember", loginMember);
        return "main";
    }
}
