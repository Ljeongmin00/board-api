# DB 구조

## users 테이블

회원 정보를 저장하는 테이블이다.

| 칼럼명 | 설명         |
|---|------------|
| id | 회원 ID, 기본키 |
|username | 사용자 이름     |
| email | 이메일        |
| password | 암호화된 비밀번호  |

## posts 테이블

게시글 정보를 저장하는 테이블이다.

| 칼럼명 | 설명 |
|---|---|
| id | 게시글 ID, 기본키 |
| title | 게시글 제목 |
| content | 게시글 내용 |
| user_id | 작성자 ID, users 테이블의 id를 참조하는 외래키 |

## comments 테이블

댓글 정보를 저장하는 테이블이다.

| 칼럼명 | 설명 |
|---|---|
| id | 댓글 ID, 기본키 |
| content | 댓글 내용 |
| post_id | 게시글 ID, posts 테이블의 id를 참조하는 외래키 |
| user_id | 작성자 ID, users 테이블의 id를 참조하는 외래키 |

# 테이블 관계

## users - posts

한 명의 회원은 여러 개의 게시글을 작성할 수 있다.
하나의 게시글은 한 명의 회원이 작성한다.

관계: `users 1:N posts`

## users - comments

한 명의 회원은 여러 개의 댓글을 작성할 수 있다.
하나의 댓글은 한 명의 회원이 작성한다.

관계: `users 1:N comments`

## posts - comments

하나의 게시글에는 여러 개의 댓글이 달릴 수 있다.
하나의 댓글은 하나의 게시글에 속한다.

관계: `posts 1:N comments`

# JPA Entity 관계

## Post 엔티티

Post는 User와 다대일 관계이다.

- 여러 게시글은 한 명의 사용자가 작성할 수 있다.
- `posts.user_id`는 `users.id`를 참조한다.
- JPA에서는 `@ManyToOne`과 `@JoinColumn(name = "user_id")`로 표현한다.

## Comment 엔티티

Comment는 Post, User와 각각 다대일 관계이다.

- 여러 댓글은 하나의 게시글에 속할 수 있다.
- 여러 댓글은 한 명의 사용자가 작성할 수 있다.
- `comments.post_id`는 `posts.id`를 참조한다.
- `comments.user_id`는 `users.id`를 참조한다.
- JPA에서는 각각 `@ManyToOne`으로 표현한다.

# SQL 복습

## 전체 데이터 확인

```sql
SELECT * FROM users;
SELECT * FROM posts;
SELECT * FROM comments;
```

## 게시글과 작성자 조회

```sql
SELECT
    p.id AS post_id,
    p.title,
    u.id AS user_id,
    u.username
FROM posts p
JOIN users u ON p.user_id = u.id;
```

## 댓글, 게시글, 작성자 조회

```sql
SELECT
    c.id AS comment_id,
    c.content AS comment_content,
    p.id AS post_id,
    p.title AS post_title,
    u.id AS user_id,
    u.username
FROM comments c
JOIN posts p ON c.post_id = p.id
JOIN users u ON c.user_id = u.id;
```

## 회원별 게시글 개수 조회

```sql
SELECT
    u.id,
    u.username,
    COUNT(p.id) AS post_count
FROM users u
LEFT JOIN posts p ON u.id = p.user_id
GROUP BY u.id, u.username;
```

## 게시글별 댓글 개수 조회

```sql
SELECT
    p.id,
    p.title,
    COUNT(c.id) AS comment_count
FROM posts p
LEFT JOIN comments c ON p.id = c.post_id
GROUP BY p.id, p.title;
```