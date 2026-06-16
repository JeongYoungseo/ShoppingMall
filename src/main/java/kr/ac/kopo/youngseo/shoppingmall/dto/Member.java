package kr.ac.kopo.youngseo.shoppingmall.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    private String username; //사용자 이름
    private String id; //아이디
    private String password;//비밀번호
    private String email;//이메일
    private String phoneNum;//핸드폰 번호
    private String address;//주소
}
