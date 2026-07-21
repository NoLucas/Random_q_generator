package quizapi;

// com.sun.net.httpserver.HttpServer는 자바에 기본으로 내장된 아주 간단한 웹 서버 도구.
// Spring 같은 프레임워크 없이도 순수 자바만으로 HTTP 서버를 띄울 수 있게 해준다.
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// [QuizServer 클래스]
// 이 프로그램의 시작점(entry point). main 메서드를 실행하면
// 8080번 포트에서 퀴즈 문제를 제공하는 웹 서버가 켜진다.
// 브라우저나 curl 같은 도구로 http://localhost:8080/random 등에 접속하면
// 문제 데이터를 JSON 형태로 받아볼 수 있다.
public class QuizServer {

    // 자바 프로그램은 항상 main 메서드부터 실행이 시작된다.
    public static void main(String[] args) throws IOException {

        // 1. 미리 정의해둔 샘플 문제들로 QuestionBank(문제 저장소)를 만든다.
        QuestionBank bank = new QuestionBank(sampleQuestions());

        // 2. 8080번 포트를 사용하는 HTTP 서버 객체를 생성한다.
        //    InetSocketAddress(8080): 이 컴퓨터의 8080번 포트에서 요청을 받겠다는 뜻.
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // 3. "/random" 경로로 요청이 들어오면 실행할 동작을 등록한다.
        //    사용자가 http://localhost:8080/random 으로 접속하면
        //    문제 저장소에서 무작위 문제 하나를 뽑아 JSON으로 응답한다.
        server.createContext("/random", exchange ->
            respond(exchange, "application/json", bank.pickRandom().toJson()));

        // 4. "/all" 경로로 요청이 들어오면 전체 문제 목록을 JSON 배열로 응답한다.
        server.createContext("/all", exchange -> {
            List<Question> list = bank.all();

            // JSON 배열 형태: [ {문제1}, {문제2}, ... ] 를 문자열로 직접 조립한다.
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                json.append(list.get(i).toJson());
                // 마지막 문제가 아니라면 쉼표(,)를 붙여서 다음 항목과 구분한다.
                if (i < list.size() - 1) json.append(",");
            }
            json.append("]");

            respond(exchange, "application/json", json.toString());
        });

        // 5. "/" (기본 경로)로 요청이 들어오면 사용법을 안내하는 텍스트를 보여준다.
        server.createContext("/", exchange -> respond(exchange, "text/plain",
            "자바 랜덤 문제 API\n" +
            "GET /random - 문제 하나를 무작위로 받기\n" +
            "GET /all - 전체 문제 목록 받기\n"));

        // 6. 서버가 요청을 처리할 때 사용할 실행자(Executor)를 설정한다.
        //    null을 넣으면 자바가 기본으로 제공하는 실행 방식을 사용한다.
        //    (별도의 스레드풀을 직접 만들지 않아도 되므로 간단한 예제에 적합)
        server.setExecutor(null);

        // 7. 서버를 실제로 시작한다. 이 시점부터 요청을 받을 수 있다.
        server.start();

        System.out.println("서버 시작됨: http://localhost:8080  (Ctrl+C로 종료)");
    }

    // 클라이언트(브라우저 등)에게 응답을 보내주는 공통 메서드.
    // exchange: 현재 요청/응답을 다루는 객체 (누가, 무엇을 요청했는지에 대한 정보를 담고 있음)
    // contentType: 응답 데이터의 종류 (예: "application/json", "text/plain")
    // body: 실제로 보낼 응답 내용(문자열)
    private static void respond(com.sun.net.httpserver.HttpExchange exchange, String contentType, String body) throws IOException {
        // 한글이 깨지지 않도록 UTF-8 인코딩으로 바이트 배열로 변환한다.
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

        // 응답 헤더에 Content-Type을 지정한다. (브라우저가 이 데이터를 어떻게 해석할지 알려줌)
        exchange.getResponseHeaders().add("Content-Type", contentType + "; charset=UTF-8");

        // 200(성공) 상태 코드와 함께 응답 바디의 길이를 알려준다.
        exchange.sendResponseHeaders(200, bytes.length);

        // try-with-resources 구문: OutputStream을 사용한 뒤 자동으로 닫아준다.
        // (자원을 직접 close()하지 않아도 되어 실수로 안 닫는 문제를 방지)
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    // 서버가 시작될 때 사용할 샘플 문제 5개를 미리 만들어두는 메서드.
    // 실제 서비스라면 DB에서 가져오겠지만, 여기서는 코드에 직접 하드코딩되어 있다.
    private static List<Question> sampleQuestions() {
        List<Question> list = new ArrayList<>();

        // new Question(문제번호, 질문, 정답, 해설) 형태로 문제를 하나씩 추가한다.
        list.add(new Question(1,
            "배열 nums = {1,2,3,4,5}의 합을 구하는 반복문에서 빈칸에 들어갈 것은? sum += ___;",
            "nums[i]",
            "배열을 순회할 때는 인덱스(i)가 아니라 그 인덱스의 실제 값(nums[i])을 더해야 합니다."));
        list.add(new Question(2,
            "i가 짝수인지 확인하는 조건은? if (___)",
            "i % 2 == 0",
            "2로 나눈 나머지가 0이면 짝수입니다."));
        list.add(new Question(3,
            "문자열 word = \"Banana\"에서 두 번째 글자를 가져오려면?",
            "word.charAt(1)",
            "인덱스는 0부터 시작하므로, 두 번째 글자는 인덱스 1입니다."));
        list.add(new Question(4,
            "\"홍길동:20,김철수:25\"를 쉼표 기준으로 나누려면?",
            "data.split(\",\")",
            "split은 구분자를 기준으로 문자열을 잘라 String 배열로 반환합니다."));
        list.add(new Question(5,
            "배열의 마지막 인덱스는 어떻게 구할까?",
            "nums.length - 1",
            "length는 배열의 칸 개수이고, 인덱스는 0부터 시작하므로 마지막 인덱스는 length-1입니다."));

        return list;
    }
}
