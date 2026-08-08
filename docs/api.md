# API 명세

## 공통 응답 형식

API 요청이 성공했을 때는 아래 형식으로 응답한다.

```json
{
  "success": true,
  "message": "요청이 성공했습니다.",
  "data":{}
}
```

## 공통 에러 응답 형식

```json
{
  "success": false,
  "status": 400,
  "message": "에러 메시지"
}
```

## 회원 API

### 회원가입

#### Request

| 항목 | 내용 |
|---|---|
| Method | POST |
| URL | /users |
| Content-Type | application/json |

#### Body

```json
{
  "username": "tester",
  "email": "tester@example.com",
  "password": "password123"
}
```

#### Error

```json
{
  "success": false,
  "status": 400,
  "message": "이미 사용 중인 이메일입니다."
}
```

## 로그인 API

### 로그인

#### Request

| 항목 | 내용 |
|---|---|
| Method | POST |
| URL | /login |
| Content-Type | application/json |

#### Body

```json
{
  "email": "tester@example.com",
  "password": "password123"
}
```

### Response

```json
{
  "success": true,
  "message": "로그인에 성공했습니다.",
  "data": {
    "id": 1,
    "username": "tester",
    "email": "tester@example.com"
  }
}
```
#### Error
```json
{
  "success": false,
  "status": 400,
  "message": "이메일 또는 비밀번호가 올바르지 않습니다."
}
```
## 게시글 API

### Request

| 항목 | 내용 |
|---|---|
| Method | POST |
| URL | /posts |
| Content-Type | application/json |

#### Body

```json
{
  "title": "첫 번째 글",
  "content": "게시글 내용입니다.",
  "userId": 1
}
```

#### Response

```json
{
  "success": true,
  "message": "게시글이 작성되었습니다.",
  "data": {
    "id": 1,
    "title": "첫 번째 글",
    "content": "게시글 내용입니다.",
    "userId": 1,
    "username": "tester"
  }
}
```
#### Error

```json
{
  "success": false,
  "status": 400,
  "message": "제목은 필수입니다."
}
```

### 게시글 목록 조회

#### Request

| 항목 | 내용 |
|---|---|
| Method | GET |
| URL | /posts?page=0&size=10&sort=id,desc |

#### Query Parameters

| 이름 | 타입 | 필수 | 설명 |
|---|---|---|---|
| page | number | X | 페이지 번호, 0부터 시작 |
| size | number | X | 한 페이지 크기 |
| sort | string | X | 정렬 조건 |

#### Response 

```json
{
  "success": true,
  "message": "요청이 성공했습니다.",
  "data": {
    "content": [
      {
        "id": 1,
        "title": "첫 번째 글",
        "content": "게시글 내용입니다.",
        "userId": 1,
        "username": "tester"
      }
    ],
    "page": 0,
    "size": 10,
    "totalElements": 1,
    "totalPages": 1,
    "last": true
  }
}
```

### 게시글 상세 조회

#### Request

| 항목 | 내용 |
|---|---|
| Method | GET |
| URL | /posts/{id} |

#### path Variables

| 이름 | 타입 | 설명 |
|---|---|---|
| id | number | 게시글 id |

#### Response

```json
{
  "success": true,
  "message": "요청이 성공했습니다.",
  "data": {
    "id": 1,
    "title": "첫 번째 글",
    "content": "게시글 내용입니다.",
    "userId": 1,
    "username": "tester"
  }
}
```
#### Error

```json
{
  "success": false,
  "status": 404,
  "message": "게시글을 찾을 수 없습니다."
}
```
### 게시글 수정

#### Request

| 항목 | 내용 |
|---|---|
| Method | PUT |
| URL | /posts/{id} |
| Content-Type | application/json |

#### Path Variables

| 이름 | 타입 | 설명 |
|---|---|---|
| id | number | 수정할 게시글 id |

#### Body

```json
{
  "title": "수정된 제목",
  "content": "수정된 내용입니다."
}
```

#### Response

```json
{
  "success": true,
  "message": "게시글이 수정되었습니다.",
  "data": {
    "id": 1,
    "title": "수정된 제목",
    "content": "수정된 내용입니다.",
    "userId": 1,
    "username": "tester"
  }
}
```

#### Error

```json
{
  "success": false,
  "status": 404,
  "message": "게시글을 찾을 수 없습니다."
}
```

### 게시글 삭제

#### Request

| 항목 | 내용 |
|---|---|
| Method | DELETE |
| URL | /posts/{id} |

#### Path Variables

| 이름 | 타입 | 설명 |
|---|---|---|
| id | number | 삭제할 게시글 id |

#### Response

```json
{
  "success": true,
  "message": "게시글이 삭제되었습니다.",
  "data": null
}
```

#### Error

```json
{
  "success": false,
  "status": 404,
  "message": "게시글을 찾을 수 없습니다."
}
```

#### Request 
| 항목 | 내용 |
|---|---|
| Method | GET |
| URL | /posts/search?keyword=Spring&page=0&size=10 |

#### Query parameters

| 이름 | 타입 | 필수 | 설명 |
|---|---|---|---|
| keyword | string | 0 | 검색어 |
| page | number | X | 페이지 번호 |
| size | number | X | 한 페이지 크기 |
| sort | string | X | 정렬 조건 |

#### Response 

게시글 목록 조회와 같은 응답 형식을 사용한다.

## 댓글 API

### 댓글 작성

#### Request

| 항목 | 내용 |
|---|---|
| Method | POST |
| URL | /posts/{postId}/comments |
| Content-Type | application/json |

#### Path Variables

| 이름 | 타입 | 설명 |
|---|---|---|
| postId | number | 게시글 id |

#### Body

```json
{
  "content": "댓글입니다.",
  "userId": 1
}
```

#### Error

```json
{
  "success": false,
  "status": 404,
  "message": "게시글을 찾을 수 없습니다."
}
```

### 댓글 목록 조회

#### Request

| 항목 | 내용 |
|---|---|
| Method | GET |
| URL | /posts/{postId}/comments |

#### Path Variables

| 이름 | 타입 | 설명 |
|---|---|---|
| postId | number | 게시글 id |

#### Response 

```json
{
  "success": true,
  "message": "댓글 목록 조회가 완료되었습니다.",
  "data": [
    {
      "id": 1,
      "content": "댓글입니다.",
      "postId": 1,
      "userId": 1,
      "username": "tester"
    }
  ]
}
```

#### Error

```json
{
  "success": false,
  "status": 404,
  "message": "게시글을 찾을 수 없습니다."
}
```