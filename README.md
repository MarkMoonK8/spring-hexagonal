# 🏗️ Spring Hexagonal Architecture

Java 21과 Spring Boot 3.2를 사용한 헥사고날 아키텍처(Hexagonal Architecture) 예제 프로젝트입니다.

## 쉽고 짧게 전체를 파악하기

여러 도서나 웹 Document 를 보고 다양한 사례와 원리를 이해해야겠지만, 본 프로젝트 구조로 한눈에 먼저 이해하고
다양한 문서를 차후에 습득한다면, 분명 더 큰 도움이 될거라 생각합니다.


## 들어가면서

면접관으로 면접을 좀 보다가 Hexagonal 관련 질문을 던지면서, 한번 만들어서 공개하고 싶단 생각이 들었습니다.(별것 아니지만 말입니다.)
허접하지만 혹시나 누군가에게 도움이 될수 있었으면 좋겠습니다.


## Hexagonal Architecture 를 꼭 도입해야 하는가

- 여러말 필요없이, 지금 이시점에의 저는 Hexagonal Architecture 로 꼭 도입을 권하고 싶습니다. 
- 제대로 완성하고, 서비스까지 성공한다면 여러분은 이 환상적인 아키텍처에서 벗어나고 싶어지지 않습니다. 

## Hexagonal Architecture 를 사용하는 가장 중요한 이유 

- 아키텍처 자체의 여러 장점이 있겠지만 저는 본질적으로 도메인 보호라고 생각합니다. 다양한 Input,그리고 외부 솔루션, 엔진, 등 여러가지 복잡한 구현이 필요할때, 변화가능성이 있는 기능은 Adapter, Port 를 통한 구현체 구현으로 언제든 변화를 주지만, 비즈니스 로직 만은 다양한 변화에도 안전하게 유지할 수 있다고 생각합니다.


## 다른거 빼고 설계시 가장 주요깊게 생각해야 할 것.

- 하위 Layer 는 상위 Layer 의 구조, 환경과 단절된(알지못하는) 구조로 설계 하는 것입니다. 상황에 따라 타협을 할 수는 있겠지만, 머리속에 이 원칙을 잃어버려서는 안됩니다.
- 즉, 도메인은 adapter 나 application 에서 유입된 Request , DTO 등의 변화 무쌍한 객체를 고려하여 작성되서는 안된다는 이야기입니다. 도메인은 그자체 도메인 모델이 필요한 정확한 모델과 구조를 가져야 합니다. 

## AI 가 만들어주는 Hexagonal Architecture

- 웹 Document 로 학습한 AI 도 분명 준수한 Hexagonal architecture 구조를 만들어 줄 겁니다. 다만 아직은 원칙없이 그때 그때 구조를 다르게 만드는것을 분명 다들 경험해 봤을겁니다. Hexagonal architecture 의 본질을 이해하고 자신만의 중심을 세운다면, AI 에 휘둘리지 않고, 혼내가며 편히 프로젝트를 완성 할 수 있을겁니다.

## 하고싶은 말 
- 하실 말씀은 issue 에 막올려주세요 (비방 빼고)


----
## 여기서부터는 AI 가 만들어주는 Text 이니 대충보세요 

## 🚀 시작하기

### 1. 사전 요구사항

- Java 21 이상
- Gradle 8.0 이상 (Gradle Wrapper 사용 시 불필요)

### 2. 프로젝트 클론 및 실행

```bash
# 프로젝트 클론
git clone <repository-url>
cd spring-hexagonal

# 의존성 다운로드 및 빌드
./gradlew build

# 애플리케이션 실행
./gradlew bootRun
```

### 3. 애플리케이션 접속

- **REST API**: http://localhost:8080/api/foods
- **H2 콘솔**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

## 📚 API 문서

### 음식 관리 API

| 메서드 | 엔드포인트 | 설명 | 요청 본문 | 응답 |
|--------|------------|------|-----------|------|
| `POST` | `/api/foods` | 음식 생성 | `CreateFoodRequest` | `Food` |
| `GET` | `/api/foods/{id}` | 음식 조회 | - | `Food` |
| `GET` | `/api/foods` | 전체 음식 조회 | - | `List<Food>` |
| `GET` | `/api/foods/category/{category}` | 카테고리별 음식 조회 | - | `List<Food>` |
| `GET` | `/api/foods/available` | 사용 가능한 음식 조회 | - | `List<Food>` |
| `GET` | `/api/foods/search?name={name}` | 음식명으로 검색 | - | `List<Food>` |
| `PUT` | `/api/foods/{id}/info` | 음식 정보 수정 | `UpdateFoodInfoRequest` | `Food` |
| `PUT` | `/api/foods/{id}/price` | 음식 가격 수정 | `UpdateFoodPriceRequest` | `Food` |
| `PUT` | `/api/foods/{id}/availability` | 음식 가용성 수정 | `UpdateFoodAvailabilityRequest` | `Food` |
| `DELETE` | `/api/foods/{id}` | 음식 삭제 | - | `204 No Content` |
| `GET` | `/api/foods/count` | 음식 개수 조회 | - | `Long` |

### 요청/응답 예시

#### 음식 생성
```bash
curl -X POST http://localhost:8080/api/foods \
  -H "Content-Type: application/json" \
  -d '{
    "name": "김치찌개",
    "description": "매콤하고 시원한 김치찌개",
    "price": 8000.00,
    "category": "한식",
    "imageUrl": "https://example.com/kimchi-jjigae.jpg"
  }'
```

**응답:**
```json
{
  "id": 1,
  "name": "김치찌개",
  "description": "매콤하고 시원한 김치찌개",
  "price": 8000.00,
  "category": "한식",
  "imageUrl": "https://example.com/kimchi-jjigae.jpg",
  "isAvailable": true,
  "createdAt": "2024-01-01T12:00:00",
  "updatedAt": "2024-01-01T12:00:00"
}
```

## 🏗️ 프로젝트 구조

```
spring-hexagonal/
├── src/main/java/com/example/spring/hexagonal/
│   ├── domain/                    # 도메인 레이어
│   │   ├── model/                # 도메인 모델
│   │   │   └── Food.java
│   │   ├── port/                 # 포트 (인터페이스)
│   │   │   ├── in/               # 인바운드 포트
│   │   │   │   └── FoodUseCase.java
│   │   │   └── out/              # 아웃바운드 포트
│   │   │       └── FoodStoragePort.java
│   │   └── service/              # 도메인 서비스
│   │       └── FoodDomainService.java
│   ├── application/              # 애플리케이션 레이어
│   │   └── service/              # 애플리케이션 서비스
│   │       └── FoodApplicationService.java
│   ├── infrastructure/           # 인프라스트럭처 레이어
│   │   ├── entity/               # JPA 엔티티
│   │   │   └── FoodEntity.java
│   │   ├── mapper/               # 도메인-엔티티 매퍼
│   │   │   └── FoodMapper.java
│   │   ├── repository/           # JPA 리포지토리
│   │   │   └── JpaFoodRepository.java
│   │   └── adapter/              # 어댑터
│   │       ├── in/               # 인바운드 어댑터 (REST Controller)
│   │       │   └── FoodControllerAdapter.java
│   │       └── out/              # 아웃바운드 어댑터 (Storage)
│   │           └── FoodStorageAdapter.java
│   └── SpringHexagonalApplication.java
```

## 🧪 테스트

### 전체 테스트 실행
```bash
./gradlew test
```

### 특정 테스트 클래스 실행
```bash
./gradlew test --tests FoodControllerAdapterTest
```

## 🏗️ 헥사고날 아키텍처 상세

### 레이어별 역할

#### 1. Domain Layer (도메인 레이어)
- **목적**: 비즈니스 로직과 도메인 규칙을 포함
- **구성요소**:
  - `model/`: 도메인 엔티티 (`Food`)
  - `port/in/`: 인바운드 포트 (`FoodUseCase`)
  - `port/out/`: 아웃바운드 포트 (`FoodStoragePort`)
  - `service/`: 도메인 서비스 (`FoodDomainService`)

#### 2. Application Layer (애플리케이션 레이어)
- **목적**: 유스케이스와 애플리케이션 서비스 구현
- **구성요소**:
  - `service/`: 애플리케이션 서비스 (`FoodApplicationService`)

#### 3. Infrastructure Layer (인프라스트럭처 레이어)
- **목적**: 외부 시스템과의 연동 구현
- **구성요소**:
  - `entity/`: JPA 엔티티 (`FoodEntity`)
  - `repository/`: JPA 리포지토리 (`JpaFoodRepository`)
  - `adapter/in/`: 인바운드 어댑터 (`FoodControllerAdapter`)
  - `adapter/out/`: 아웃바운드 어댑터 (`FoodStorageAdapter`)
  - `mapper/`: 도메인과 엔티티 간 변환 (`FoodMapper`)

### 의존성 방향

```
Infrastructure Adapter (in) → Application Layer → Domain Layer
     ↓
Infrastructure Adapter (out) → Domain Layer
```

### 핵심 원칙

1. **도메인 보호**: 비즈니스 로직은 외부 변화에 영향받지 않음
2. **의존성 역전**: 고수준 모듈이 저수준 모듈에 의존하지 않음
3. **포트와 어댑터**: 인터페이스를 통한 느슨한 결합
4. **테스트 용이성**: 각 레이어를 독립적으로 테스트 가능
