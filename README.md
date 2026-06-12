# DataPersistence-Youngjo — S-Semi 데이터 영속성 POC

S-Semi 시료 관리 시스템 POC 2 — H2 파일 기반 DB로 CRUD 및 데이터 영속성 구현.

---

## POC 구성

| # | 항목 | 상태 |
|---|------|------|
| 1 | MVC 스켈레톤 코드 | ✅ 완료 |
| 2 | 데이터 영속성 처리 (H2 DB) | ✅ 완료 |
| 3 | 데이터 모니터링 Tool | 🔲 예정 |
| 4 | Dummy 데이터 생성 Tool | 🔲 예정 |

---

## POC 2 — 데이터 영속성

### 핵심 개념
앱을 재실행해도 데이터가 유지되는 성질.
H2 파일 기반 DB(`./data/ssemi.mv.db`)에 저장 — 인메모리 아님.

### 패키지 구조

```
src/main/java/ssemi/
├── Main.java                       # CRUD 콘솔 루프
├── db/
│   └── DatabaseManager.java        # H2 연결, 스키마 자동 초기화
├── model/
│   └── Sample.java                 # 시료 도메인 객체
└── repository/
    └── SampleRepository.java       # JDBC 기반 CRUD
```

### CRUD 기능

| 메뉴 | 동작 | SQL |
|------|------|-----|
| [1] 시료 등록 | Create | `INSERT INTO SAMPLE` |
| [2] 전체 조회 | Read   | `SELECT * FROM SAMPLE` |
| [3] 재고 수정 | Update | `UPDATE SAMPLE SET STOCK = ?` |
| [4] 시료 삭제 | Delete | `DELETE FROM SAMPLE WHERE SAMPLE_ID = ?` |

---

## 기술 스택

- Java 17
- Gradle 8.7
- H2 2.2.224 (파일 기반: `jdbc:h2:./data/ssemi`)
- 순수 JDBC (ORM 없음)

---

## 실행 방법

```bash
# 빌드
./gradlew build

# 실행
./gradlew run
```

> Windows 한글 출력: `chcp 65001` 후 실행

---

## 영속성 검증

```
1. gradlew run → [1] 시료 등록
2. [0] 종료
3. gradlew run 재실행 → [2] 전체 조회
4. 이전에 등록한 데이터 유지 확인
```

---

## DB 직접 조회 (H2 웹 콘솔)

앱 종료 후:

```bash
java -cp ~/.gradle/caches/modules-2/files-2.1/com.h2database/h2/2.2.224/*/h2-2.2.224.jar org.h2.tools.Console
```

- JDBC URL: `jdbc:h2:./data/ssemi`
- User: `sa` / Password: (빈칸)
