This API is for korean student


# Random Quiz Generator (quiz-api)

A simple API server that provides random quiz questions, built entirely with pure Java without any external frameworks or libraries.

This learning project uses only `com.sun.net.httpserver.HttpServer`, which is included in the Java standard library. It is designed to help beginners understand how an HTTP server works without using frameworks such as Spring.

## File Structure

* `Question.java`
  A data class that stores information about a single question, including its ID, question text, answer, and explanation.
  The `toJson()` method converts the object into a JSON-formatted string.

* `QuestionBank.java`
  A repository class that stores multiple `Question` objects in a list.
  It can select one random question using `pickRandom()` or return the entire question list using `all()`.

* `QuizServer.java`
  The entry point of the program containing the `main` method.
  It starts an HTTP server on port `8080` and returns quiz data in JSON format depending on the requested URL path.
  The server includes five sample questions.

## How to Run

### 1. Compile

```bash
javac -d . Question.java QuestionBank.java QuizServer.java
```

Because the files are declared as part of the `quizapi` package, a `quizapi/` directory will be created in the current directory. The compiled `.class` files will be stored inside it.

### 2. Run

```bash
java quizapi.QuizServer
```

When the server starts successfully, the following message will appear:

```text
Server started: http://localhost:8080  (Press Ctrl+C to stop)
```

## API Usage

While the server is running, open the following URLs in a web browser or send requests using `curl`.

### GET `http://localhost:8080/`

Displays a simple guide explaining how to use the API.

### GET `http://localhost:8080/random`

Randomly selects one of the stored questions and returns it in JSON format.

Example:

```json
{"id":1,"question":"...","answer":"...","explanation":"..."}
```

### GET `http://localhost:8080/all`

Returns all stored questions as a JSON array.

Example:

```json
[
  {"id":1,"question":"...","answer":"...","explanation":"..."},
  {"id":2,"question":"...","answer":"...","explanation":"..."}
]
```

## Notes

* The question data is hardcoded inside the `sampleQuestions()` method in `QuizServer.java`.
  To add or modify questions, edit the following section inside the method:

```java
list.add(new Question(...));
```

* JSON strings are created manually without using external JSON libraries such as Gson or Jackson.
  See the `Question.toJson()` method for the JSON conversion logic.

* Compiled `.class` files are excluded from Git tracking through the `.gitignore` file.



-------------------------------------------------------------------------------------

# Random Quiz Generator (quiz-api)

순수 자바(외부 프레임워크/라이브러리 없이)로 만든 간단한 랜덤 퀴즈 문제 제공 API 서버입니다.
자바 표준 라이브러리에 내장된 com.sun.net.httpserver.HttpServer만 사용해서
Spring 같은 프레임워크 없이도 HTTP 서버가 어떻게 동작하는지 익힐 수 있도록 만든 학습용 프로젝트입니다.

## 파일 구성

- Question.java
  문제 1개의 정보(번호, 질문, 정답, 해설)를 담는 데이터 클래스.
  toJson() 메서드로 자기 자신을 JSON 문자열로 변환할 수 있습니다.

- QuestionBank.java
  여러 개의 Question을 리스트로 보관하는 저장소 클래스.
  무작위로 문제 하나를 뽑거나(pickRandom), 전체 목록을 반환(all)합니다.

- QuizServer.java
  프로그램의 시작점(main 메서드). 8080번 포트로 HTTP 서버를 띄우고,
  요청 경로에 따라 문제를 JSON으로 응답합니다. 서버 안에 샘플 문제 5개가 포함되어 있습니다.

## 실행 방법

1. 컴파일
   javac -d . Question.java QuestionBank.java QuizServer.java

   (quizapi 패키지로 선언되어 있으므로, 현재 폴더에 quizapi/ 디렉터리가 생성되며
    그 안에 .class 파일들이 만들어집니다.)

2. 실행
   java quizapi.QuizServer

   실행하면 아래와 같은 메시지가 출력됩니다.
   서버 시작됨: http://localhost:8080  (Ctrl+C로 종료)

## API 사용법

서버가 켜진 상태에서 브라우저나 curl로 아래 주소에 접속하면 됩니다.

- GET http://localhost:8080/
  사용법 안내 텍스트를 보여줍니다.

- GET http://localhost:8080/random
  저장된 문제 중 하나를 무작위로 골라 JSON으로 반환합니다.
  예)
  {"id":1,"question":"...","answer":"...","explanation":"..."}

- GET http://localhost:8080/all
  저장된 전체 문제 목록을 JSON 배열로 반환합니다.
  예)
  [{"id":1,...}, {"id":2,...}, ...]

## 참고

- 문제 데이터는 QuizServer.java의 sampleQuestions() 메서드 안에 하드코딩되어 있습니다.
  문제를 추가/수정하려면 이 메서드 안의 list.add(new Question(...)) 부분을 편집하면 됩니다.
- JSON 변환은 외부 라이브러리(Gson, Jackson 등) 없이 문자열을 직접 조립해서 만듭니다(Question.toJson 참고).
- 컴파일된 .class 파일은 .gitignore에 의해 git 추적에서 제외됩니다.
