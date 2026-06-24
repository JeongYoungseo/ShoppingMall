package kr.ac.kopo.youngseo.shoppingmall.service;

import kr.ac.kopo.youngseo.shoppingmall.dto.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(
                1L, "반팔가디건", 20000, "/imgs/outer1.png",
                "OUTER",
                "가볍고 부드러운 소재로 제작된 반팔 가디건입니다.\n" +
                "어떤 스타일과도 잘 어울리는 베이직한 디자인으로,\n" +
                "봄·여름 데일리 룩으로 제격입니다.\n" +
                "신축성이 뛰어나 활동성이 좋으며, 세탁 후에도 형태가 유지됩니다."
        ));
        products.add(new Product(
                2L, "트위드자켓", 30000, "/imgs/outer2.png",
                "OUTER",
                "고급스러운 트위드 소재의 자켓입니다.\n" +
                "클래식한 체크 패턴이 포인트가 되며,\n" +
                "오피스 룩부터 캐주얼 스타일링까지 폭넓게 활용할 수 있습니다.\n" +
                "안감 처리가 되어 있어 착용감이 편안합니다."
        ));

        products.add(new Product(
                3L, "반팔 셔츠", 15000, "/imgs/top1.png",
                "TOP",
                "깔끔한 라인의 반팔 셔츠입니다.\n" +
                "통기성이 좋은 면 혼방 소재로 제작되어 여름에도 쾌적하게 착용할 수 있습니다.\n" +
                "슬림핏 디자인으로 깔끔하게 연출할 수 있으며,\n" +
                "다양한 하의와 매칭하기 좋습니다."
        ));
        products.add(new Product(
                4L, "긴팔 셔츠", 18000, "/imgs/top2.png",
                "TOP",
                "포멀하면서도 캐주얼하게 연출 가능한 긴팔 셔츠입니다.\n" +
                "부드러운 소재와 여유로운 핏으로 편안한 착용감을 제공합니다.\n" +
                "단독으로도, 레이어드 스타일에도 잘 어울립니다.\n" +
                "세탁이 간편하고 구김이 적어 관리가 쉽습니다."
        ));
        products.add(new Product(
                5L, "롱데님팬츠", 15000, "/imgs/bottom.png",
                "BOTTOM",
                "편안한 착용감과 세련된 디자인을 자랑하는 롱데님팬츠입니다.\n" +
                "다리라인을 여유 있게 커버해 주면서 군더더기 없이 와이드하게 떨어지는 핏으로\n" +
                "체형에 관계없이 모두가 만족할 수 있습니다.\n" +
                "탄탄하고 신축성 좋은 히든 밴딩으로 제작되어 오래 착용해도 편안합니다.\n" +
                "후들후들 얇고 가벼운 코튼 소재로 여름에도 시원하게 착용 가능합니다."
        ));

        products.add(new Product(
                6L, "미니스커트", 25000, "/imgs/skirt.png",
                "SKIRT",
                "트렌디한 실루엣의 미니스커트입니다.\n" +
                "부드럽고 가벼운 소재로 제작되어 활동하기 편하며,\n" +
                "허리 밴딩 처리로 어떤 체형에도 잘 맞습니다.\n" +
                "다양한 탑과 조합해 다채로운 스타일을 연출해 보세요."
        ));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long productId) {
        return products.stream()
                .filter(product -> product.getProductId().equals(productId))
                .findFirst()
                .orElse(null);
    }

    public List<Product> getProductsByCategory(String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
}
