package kr.ac.kopo.youngseo.shoppingmall.service;

import kr.ac.kopo.youngseo.shoppingmall.dto.Member;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {
    private final List<Member> members = new ArrayList<>();

    public MemberService() {
        members.add(
                new Member(
                        "정영서",
                        "jj1663",
                        "1234",
                        "jj1663@naver.com",
                        "01082864493",
                        "서울 광진구"
                        )
        );
        members.add(
                new Member(
                        "김경희",
                        "kkh",
                        "2222",
                        "oakkkh@naver.com",
                        "01075236561",
                        "서울 광진구"
                )
        );
        members.add(
                new Member(
                        "김호석",
                        "khs",
                        "1111",
                        "khs0222@naver.com",
                        "01088358468",
                        "수원 장안구"
                )
        );

    }
    public void join(Member member){
        members.add(member);
        System.out.println("회원가입 성공!");
        System.out.println(member.getUsername());
        System.out.println(member.getId());
    }
    public Member findByUsername(String username){
        return members.stream()
                .filter(member ->
                        member.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    public Member findById(String id){
        return members.stream()
                .filter(member ->
                        member.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
