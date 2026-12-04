# ☕ 2026 Java 2

[2026_Java1](https://github.com/seeun-jang/2026_Java1)에 이어 배열 심화부터 파일 입출력, 예외 처리, Swing GUI, JDBC까지 실습한 코드 모음입니다.
폴더 이름(`aiMMDD`)은 수업 날짜입니다.

> 인공지능소프트웨어학과 · 장세은

## 📚 주차별 내용

| 폴더 | 주제 | 대표 파일 |
|---|---|---|
| `ai0818` | 배열 기초 | `ArrayTest01~03.java` |
| `ai0825` | 배열 복사 · 정렬 · 뒤집기 | `CopyArray.java`, `DeepCopyArray.java`, `SortArray.java`, `LABRandomWiseSaying.java` |
| `ai0901` | 가변 배열 · 다차원 배열 · 메서드 | `DynamicArray1~2.java`, `MultiArrayTest1~3.java`, `UserMethodTest1~2.java` |
| `ai0908` | 오버로딩 · 반환값 | `OverLoadingTest.java`, `ReturnArrayTest.java`, `LabSimpleCalc.java` |
| `ai0915` | 파일 읽기 · 로또/비밀번호 생성기 | `FileReaderTest1~3.java`, `LottoGenerator.java`, `PasswordGenerator.java` |
| `ai0922` | 파일 쓰기 · 복사 · 암호화 | `FileWriterTest1.java`, `ImageFileCopy.java`, `LAB_EncryptMessage.java`, `LAB_DecryptMessage.java` |
| `ai0929` | 예외 처리 · 첫 Swing 창 | `RunTimeExceptionTest1~2.java`, `ThrowsTest1~2.java`, `FirstFrame.java`, `ButtonTest.java` |
| `ai1006` | 체크박스 · 라디오 버튼 | `CheckBoxTest.java`, `RadioButtonTest.java` |
| `ai1013` | 레이아웃 · 텍스트 입력 · 이미지 | `FlowLayoutTest.java`, `TextFieldAreaPasswordTest.java`, `ComboBoxImageTest.java` |
| `ai1027` | Border/Grid 레이아웃 · 마우스 이벤트 | `BorderTest.java`, `GridTest.java`, `MouseEventTest.java` |
| `ai1028` | 그래픽 · 마우스로 선 그리기 | `GraphicPanel.java`, `MouseLinePanel.java`, `PetStyle.java` |
| `ai1103` | 메뉴 | `MenuTest.java`, `MenuStyle.java` |
| `book_management` | **도서 관리 프로그램** (Swing + JDBC) | `controller/`, `domain/Book.java`, `repository/`, `view/BookSearchPan.java` |
| `center` · `repository` | 창 가운데 배치 · DB 연결 공통 코드 | `CenterFrame.java`, `JDBCConnector.java` |

## 📖 도서 관리 프로그램

`book_management`는 Controller · Domain · Repository · View로 나눈 Swing 프로그램입니다.
Oracle DB(로컬 XE)에 JDBC로 연결해 도서를 검색합니다.

```text
book_management/
├── controller/BookController.java
├── domain/Book.java
├── repository/BookRepository.java, JDBCConnecter.java
└── view/BookSearchPan.java, center/
```

> DB 계정과 비밀번호는 코드에 적지 않고 환경 변수로 넣습니다. IntelliJ의 **Run → Edit Configurations → Environment variables**에 `DB_USER=계정이름;DB_PASSWORD=비밀번호`를 넣고 실행하세요. 접속 주소는 로컬 Oracle XE(`localhost:1521/xe`)입니다.

## ▶️ 실행 방법

IntelliJ IDEA로 저장소를 열고 각 파일의 `main` 메서드를 실행합니다.
파일 입출력 예제는 저장소 루트의 `myData1.txt`, `secretMessage.txt` 등을 읽습니다.
