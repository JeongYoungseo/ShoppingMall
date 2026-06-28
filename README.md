# 🛍️ SHOP - Spring Boot 쇼핑몰 웹 프로젝트

## 📖 프로젝트 소개
SHOP은 Spring Boot를 기반으로 제작한 쇼핑몰 웹 애플리케이션입니다.
회원가입과 로그인 기능을 통해 회원을 관리하고, 상품 조회 및 상품 상세 확인, 장바구니 기능 등을 구현하여 실제 온라인 쇼핑몰의 기본적인 기능을 제공합니다.
데이터베이스를 사용하지 않고 Java Collection(List)을 활용하여 데이터를 관리하였으며, Spring MVC 구조를 적용하여 Controller, Service, DTO를 분리함으로써 유지보수성과 확장성을 고려하여 개발하였습니다.

# 👨‍💻 개발 환경

### Environment
* Java 21
* Spring Boot 4
* Gradle
* IntelliJ IDEA

### Backend
* Spring MVC
* Spring Security
* Thymeleaf
* Lombok

### Frontend
* HTML5
* CSS3
* Thymeleaf Template

### Data
* Java Collection(List)
* HttpSession

# 📂 프로젝트 구조
src
 ├── controller
 │    ├── HomeController
 │    ├── ProductController
 │    ├── MemberController
 │    └── CartController
 │
 ├── service
 │    ├── ProductService
 │    ├── MemberService
 │    └── CartService
 │
 ├── dto
 │    ├── Product
 │    ├── Member
 │    └── CartItem
 │
 ├── config
 │    └── SecurityConfig
 │
 ├── templates
 │    ├── main
 │    ├── member
 │    ├── product
 │    └── cart
 │
 └── static
      ├── css
      └── images

# ✨ 주요 기능

## 🏠 메인 페이지
* 쇼핑몰 메인 화면 제공
* 카테고리 메뉴 구성
* NEW ARRIVALS 상품 출력
* BEST SELLERS 상품 출력

## 👤 회원 기능
* 회원가입
* 로그인
* HttpSession을 이용한 로그인 상태 유지
* 마이페이지 회원 정보 조회

## 👕 상품 기능
* 상품 목록 조회
* 카테고리별 상품 조회
* 상품 상세 정보 조회

## 🛒 장바구니 기능
* 상품 장바구니 추가
* 장바구니 상품 조회
* 총 결제 금액 계산

# 🛠 사용 기술

| 기술              | 적용 내용                        |
| --------------- | ---------------------------- |
| Spring Boot     | 프로젝트 구성 및 웹 애플리케이션 개발        |
| Spring MVC      | Controller-Service-DTO 구조 적용 |
| Thymeleaf       | 동적 웹 페이지 구현                  |
| Spring Security | 보안 설정 및 접근 관리                |
| HttpSession     | 로그인 및 장바구니 정보 관리             |
| Java Collection | 상품 및 회원 데이터 저장               |
| Lombok          | DTO 코드 간소화                   |
| HTML/CSS        | 사용자 인터페이스 구현                 |
| Gradle          | 프로젝트 빌드 및 의존성 관리             |

---

# 📷 실행 화면

### 메인 화면
* 메인 페이지
* 카테고리 메뉴
* 추천 상품 출력

### 로그인
* 로그인 기능
* 회원 인증

### 회원가입
* 회원 정보 등록

### 상품 목록
* 카테고리별 상품 조회

### 상품 상세
* 상품 정보 확인
* 장바구니 담기

### 장바구니
* 선택 상품 확인
* 총 결제 금액 확인

### 마이페이지
* 회원 정보 조회
* 주문 내역 확인

# 💡 프로젝트 특징
* Spring MVC 구조를 적용하여 계층별 역할을 분리
* Controller와 Service를 분리하여 유지보수성을 향상
* Thymeleaf를 활용한 서버 사이드 렌더링 구현
* HttpSession을 이용한 로그인 및 장바구니 관리
* Java Collection을 활용하여 데이터베이스 없이 기능 구현
* 향후 MySQL 연동이 가능하도록 확장성을 고려한 구조 설계
