# hsu

한성대학교 수업 실습 모음입니다. 과목별로 폴더를 나눴고, 폴더 이름 뒤에 사용 언어를 붙였습니다. 학기는 아래 표에 적었습니다(`24-1`은 2024년 1학기).

| 폴더 | 학기 | 과목 | 내용 |
|---|---|---|---|
| [`progbasic-c`](progbasic-c) | 24-1 | 컴퓨터프로그래밍 | C 실습 코드 (파일 이름 앞 숫자가 주차, 01~13) |
| [`webdev-js`](webdev-js) | 26-2 | 웹프로그래밍 | 주차별 HTML·CSS·JavaScript 실습 (DOM, 이벤트, 캔버스, 웹 스토리지, Map, Node.js 서버, MySQL) |
| [`bigdata-py`](bigdata-py) | 26-2 | 빅데이터기초 | Python 실습 노트북 1~6, pandas |
| [`datacomm-py`](datacomm-py) | 26-2 | 데이터통신 | Python 소켓 TCP·UDP 클라이언트/서버 |
| [`oop-java`](oop-java) | 26-2 | 객체지향언어 | Java 실습 (명품자바 3~12장 예제, 과제) |

## 컴퓨터프로그래밍(C) 실행

문제마다 `q1()`, `q2()`처럼 함수로 나눠 두었습니다(합친 주차는 `q1_1`, `off1`처럼 파트를 붙임). `main()`에서 실행할 문제 하나만 주석을 풀고 `cc 05.c && ./a.out`처럼 실행합니다.

## 웹프로그래밍 폴더 구조

```
webdev-js/            폴더 번호는 수업 주차 (8주차 없음)
├─ tree.jpg          여러 주차가 같이 쓰는 이미지
├─ 01/               HTML·CSS 기초
├─ 02/               JavaScript 기초 (카운터, 반복문, 계산)
├─ 03/               함수·객체 (시계, 식물 키우기)
├─ 04/               DOM 선택·생성·삭제
├─ 05/               마우스 휠, 키보드 이벤트
├─ 06/               캔버스 그리기, 타이머
├─ 07/               쿠키, localStorage, Web Worker
├─ 09/               DOM 탐색, Map 객체
├─ 10/               Node.js 서버 (http, Express)
├─ 11/               Express 라우팅 (query, params, body)
├─ 12/               Express + MySQL 회원, 게시판 (저장, 목록)
├─ 13/               Express + MySQL + EJS 굿즈 관리 (목록, 등록, 검색, 삭제)
└─ 14/               13에 method-override로 수정(PUT), 삭제(DELETE) 적용
```

HTML 파일을 브라우저로 열면 바로 확인할 수 있습니다. `10`, `11`, `12`, `13`, `14`는 해당 폴더에서 `npm install` 후 `node *.js`(`13`, `14`는 `node app.js`)로 실행합니다. `12`는 MySQL에 `webdev` 데이터베이스와 `board`, `user` 테이블이, `13`, `14`는 `webdev` 데이터베이스에 `hwTable` 테이블(`goods_no`, `goods`, `price`, `quantity`)이 있어야 합니다.

## 객체지향언어 폴더 구조

```
oop-java/
├─ src/
│  ├─ ch03_looparray/    반복문, 배열, 예외 처리
│  ├─ ch04_class/        클래스와 객체, static
│  ├─ ch05_inheritance/  상속
│  ├─ ch06_package/      Math, StringBuffer, StringTokenizer
│  ├─ ch07_collection/   컬렉션, 제네릭
│  ├─ ch08_io/           파일 입출력
│  ├─ ch09_gui/          스윙 프레임, 배치관리자
│  ├─ ch10_event/        마우스·키 이벤트
│  ├─ ch11_component/    스윙 컴포넌트
│  ├─ ch12_graphics/     그래픽
│  └─ report/            과제 (Report6: 공학용 계산기, Hangman 등)
├─ data/                 ch08 예제가 읽고 쓰는 파일
└─ images/               ch11 예제 이미지
```

Eclipse에서 File → Import → Existing Projects into Workspace로 이 폴더를 불러온 뒤, 파일을 우클릭해 Run As → Java Application으로 실행합니다. 예제가 `data/`, `images/`를 상대경로로 읽기 때문에 프로젝트 폴더에서 실행해야 합니다. 빌드 결과물(`bin/`)은 올리지 않습니다.
