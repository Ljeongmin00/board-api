# Board API

## 프로젝트 소개

Spring Boot와 MySQL을 사용해 만든 게시판 백엔드 API 프로젝트입니다.

회원가입, 로그인, 게시글 CRUD, 댓글 기능을 구현했으며,
JPA를 사용해 회원, 게시글, 댓글 데이터를 MySQL에 저장합니다.

REST API 설계, JPA Entity 관계 매핑, 유효성 검사, 예외처리,
검색, 페이징, 테스트 코드를 학습하고 적용하는 것을 목표로 했습니다.

## 기술 스택

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- BCrypt Password Encoder

### Database Tool
- MySQL
- DBeaver

### API Test Tool
- Postman

### Development Tool
- IntelliJ IDEA
- Git
- GitHub

### Test
- JUnit 5
- Spring Boot Test

## 주요 기능

### 회원
- 회원가입
- 이메일 중복 검사
- 로그인
- 비밀번호 암호화 저장

### 게시글
- 게시글 작성
- 게시글 목록 조회
- 게시글 상세 조회
- 게시글 수정
- 게시글 삭제
- 게시글 검색
- 게시글 페이징

### 댓글
- 댓글 작성
- 게시글별 댓글 목록 조회

### 공통
- 공통 성공 응답 형식
- 공통 에러 응답 형식
- 요청 유효성 검사

## 프로젝트 구조

```text
src/main/java/com/example/board
├── config
├── controller
├── domain
├── dto
├── exception
├── repository
└── service
```

### 패키지 역할

- `config`: 설정 클래스
- `controller`: HTTP 요청/응답 처리
- `service`: 비즈니스 로직 처리
- `repository`: 데이터베이스 접근
- `domain`: JPA Entity
- `dto`: 요청/응답 객체
- `exception`: 예외 처리

## API 요약

### 회원 API

| Method | URL | 설명 |
|---|---|---|
| POST | `/users` | 회원가입 |
| POST | `/login` | 로그인 |

### 게시글 API

| Method | URL | 설명 |
|---|---|---|
| POST | `/posts` | 게시글 작성 |
| GET | `/posts` | 게시글 목록 조회 |
| GET | `/posts/{id}` | 게시글 상세 조회 |
| PUT | `/posts/{id}` | 게시글 수정 |
| DELETE | `/posts/{id}` | 게시글 삭제 |
| GET | `/posts/search` | 게시글 검색 |

### 댓글 API

| Method | URL | 설명 |
|---|---|---|
| POST | `/posts/{postId}/comments` | 댓글 작성 |
| GET | `/posts/{postId}/comments` | 댓글 목록 조회|


## 실행 방법

### 1. MySQL 데이터베이스 생성

```sql
CREATE DATABASE board_db;
```

### 2. application.properties 설정

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/board_db?serverTimezone=Asia/Seoul&characterEncoding=UTF-8
spring.datasource.username=root
spring.datasource.password=본인비밀번호
```

### 3. 서버 실행

```bash
./gradlew bootRun
```

또는 IntelliJ에서 `BoardApplication`을 실행합니다.

### 4. API 테스트

Postman으로 아래 API를 호출합니다.

- `POST http://localhost:8080/users`
- `POST http://localhost:8080/login`
- `GET http://localhost:8080/posts`

## DB 구조 요약

- `users`: 회원 정보
- `posts`: 게시글 정보
- `comments`: 댓글 정보

### 관계

- User 1명은 여러 Post를 작성할 수 있습니다.
- User 1명은 여러 Comment를 작성할 수 있습니다.
- Post 1개는 여러 Comment를 가질 수 있습니다.

## 학습 포인트

- Spring Boot로 REST API 구현
- DTO를 통한 요청/응답 분리
- JPA Entity와 Repository 사용
- User, Post, Comment 관계 매핑
- BCrypt를 사용한 비밀번호 암호화
- 공통 응답/에러 응답 설계
- 검색 및 페이징 기능 구현
- Service 테스트 코드 구성

## 앞으로 개선할 점

- JWT 기반 인증 적용
- 댓글 수정/삭제 기능 추가
- 게시글 권한 검증 추가
- 프론트엔드 React 화면 연결
- 배포 환경 구성

## 문서

- [API 명세](docs/api.md)
- [트러블슈팅 기록](docs/troubleshooting.md)
- [DB 구조](docs/db.md)
- [API 테스트 시나리오](docs/test-scenario.md)
