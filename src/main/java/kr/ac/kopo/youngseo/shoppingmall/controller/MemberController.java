package kr.ac.kopo.youngseo.shoppingmall.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.youngseo.shoppingmall.dto.Member;
import kr.ac.kopo.youngseo.shoppingmall.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/member")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService){
        this.memberService = memberService;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }
    @PostMapping("/login")
    public String login(@RequestParam String id, @RequestParam String password, HttpSession session, Model model){
        Member member = memberService.findById(id);
        if(member != null && member.getPassword().equals(password)){
            session.setAttribute("loginMember", member);
            return "redirect:/main";
        }
        model.addAttribute("errorMsg", "아이디 또는 비밀번호가 일치하지 않습니다.");
        return "login";
    }
    @GetMapping("/join")
    public String join(){
        return "join";
    }
    @PostMapping("/join")
    public String join(Member member){
        memberService.join(member);
        return "redirect:/member/login";
    }
    @GetMapping("/mypage")
    public String mypage(HttpSession session, Model model){
        Member loginMember = (Member) session.getAttribute("loginMember");
        if(loginMember == null){
            return "redirect:/member/login";
        }
        model.addAttribute("member",loginMember);
        return "mypage";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/main";
    }


}
