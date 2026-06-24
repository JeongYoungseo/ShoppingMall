package kr.ac.kopo.youngseo.shoppingmall.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Long productId;
    private String name;
    private int price;
    private String image;
    private String category;    // 카테고리: OUTER, TOP, BOTTOM, SKIRT
    private String description; // 상품 개별 설명
}
