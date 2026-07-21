package quizapi;

// [Question 클래스]
// 퀴즈 문제 "한 개"의 정보를 담는 상자(데이터 클래스)입니다.
// 문제 번호, 문제 내용, 정답, 해설을 하나로 묶어서 관리합니다.
public class Question {

    // final: 한 번 값이 정해지면 나중에 바꿀 수 없는 변수라는 뜻
    // (문제를 만들고 나서 내용이 실수로 바뀌는 것을 방지하기 위함)

    final int id;            // 문제 번호 (예: 1, 2, 3 ...)
    final String question;   // 문제 내용 (질문 텍스트)
    final String answer;     // 정답
    final String explanation; // 정답에 대한 해설(왜 이 답이 맞는지 설명)

    // 생성자: new Question(...) 으로 객체를 만들 때 호출되는 초기화 함수
    // 매개변수로 받은 값들을 위에서 선언한 필드에 각각 저장한다.
    public Question(int id, String question, String answer, String explanation) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.explanation = explanation;
    }

    // 이 문제 객체를 JSON 문자열로 변환하는 메서드
    // 외부 JSON 라이브러리(Gson, Jackson 등) 없이 순수 자바 문자열 조합만으로
    // 직접 JSON 형식({"key":"value", ...})을 만들어낸다.
    // 예: {"id":1,"question":"...","answer":"...","explanation":"..."}
    public String toJson() {
        return "{"
            + "\"id\":" + id + ","
            + "\"question\":\"" + escape(question) + "\","
            + "\"answer\":\"" + escape(answer) + "\","
            + "\"explanation\":\"" + escape(explanation) + "\""
            + "}";
    }

    // 문자열 안에 JSON 형식을 깨뜨릴 수 있는 특수문자가 있으면
    // 앞에 백슬래시(\)를 붙여서 안전하게 처리(이스케이프)하는 메서드.
    // - 역슬래시(\)는 \\ 로
    // - 큰따옴표(")는 \" 로
    // - 줄바꿈(\n)은 \\n 문자로
    // 바꿔주지 않으면 JSON을 읽는 쪽(브라우저, 다른 프로그램)에서 파싱 오류가 발생한다.
    private static String escape(String text) {
        return text.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n");
    }
}
