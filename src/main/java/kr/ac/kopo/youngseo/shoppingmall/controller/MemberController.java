package kr.ac.kopo.youngseo.shoppingmall.controller;

import kr.ac.kopo.youngseo.shoppingmall.dto.Member;
import kr.ac.kopo.youngseo.shoppingmall.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
    public String mypage(){
        return "mypage";
    }


}
