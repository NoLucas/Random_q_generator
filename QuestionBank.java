package quizapi;

import java.util.List;
import java.util.Random;

// [QuestionBank 클래스]
// 여러 개의 Question(문제)을 리스트로 모아서 보관하는 "문제 저장소" 역할.
// 외부에서 요청이 오면 저장된 문제 중 하나를 무작위로 골라서 돌려주거나,
// 전체 문제 목록을 그대로 돌려주는 기능을 제공한다.
public class QuestionBank {

    // 문제들을 담아두는 리스트 (한 번 초기화되면 리스트 자체는 바뀌지 않음)
    private final List<Question> questions;

    // 무작위 숫자를 뽑기 위한 Random 객체
    // (필드로 한 번만 만들어두고 계속 재사용한다. 매번 새로 만들면 비효율적)
    private final Random random = new Random();

    // 생성자: 외부에서 만들어진 문제 리스트를 받아서 저장한다.
    public QuestionBank(List<Question> questions) {
        this.questions = questions;
    }

    // 저장된 문제 중에서 무작위로 하나를 골라 반환하는 메서드
    public Question pickRandom() {
        // random.nextInt(n)은 0 이상 n 미만의 정수를 무작위로 반환한다.
        // 즉, questions.size()가 5라면 0~4 중 하나의 인덱스를 뽑는다.
        int index = random.nextInt(questions.size());
        return questions.get(index);
    }

    // 저장된 모든 문제 리스트를 그대로 반환하는 메서드
    public List<Question> all() {
        return questions;
    }
}
