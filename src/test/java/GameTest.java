import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    // ── 01. 게임 생성 ─────────────────────────────────────────

    @Test
    void createGame() {
        assertThat(game).isNotNull();
    }

    // ── 02~04. 유효성 검사 ────────────────────────────────────

    @Test
    void throwIllegalArgumentExceptionInvalidInput() {
        assertIllegalArgument(null);       // null
        assertIllegalArgument("12");       // 2자리
        assertIllegalArgument("1234");     // 4자리
        assertIllegalArgument("12s");      // 문자 포함
        assertIllegalArgument("121");      // 중복 숫자
    }

    // ── 05. 3스트라이크 (정답) ────────────────────────────────

    @Test
    void returnSolvedResultIfMatchedNumber() {
        generateQuestion("123");
        assertMatchedNumber(game.guess("123"), true, 3, 0);
    }

    // ── 06. 0스트라이크 0볼 (완전 불일치) ─────────────────────

    @Test
    void returnSolvedResultIfUnMatchedNumber() {
        generateQuestion("123");
        assertMatchedNumber(game.guess("456"), false, 0, 0);
    }

    // ── 07~08. 부분 일치 ──────────────────────────────────────

    @Test
    void returnUnSolvedResultIfSomeMatchedNumber() {
        generateQuestion("123");
        assertMatchedNumber(game.guess("120"), false, 2, 0); // 2스트라이크 0볼
        assertMatchedNumber(game.guess("061"), false, 0, 1); // 0스트라이크 1볼
        assertMatchedNumber(game.guess("136"), false, 1, 1); // 1스트라이크 1볼
        assertMatchedNumber(game.guess("321"), false, 1, 2); // 1스트라이크 2볼
        assertMatchedNumber(game.guess("240"), false, 0, 1); // 0스트라이크 1볼
    }

    // ── Helper Methods ────────────────────────────────────────

    private void generateQuestion(String questionNumber) {
        game.question = questionNumber;
    }

    private void assertMatchedNumber(GuessResult result,
                                     boolean solved, int strikes, int balls) {
        assertThat(result).isNotNull();
        assertThat(result.isSolved()).isEqualTo(solved);
        assertThat(result.getStrikes()).isEqualTo(strikes);
        assertThat(result.getBalls()).isEqualTo(balls);
    }

    private void assertIllegalArgument(String guessNumber) {
        try {
            game.guess(guessNumber);
            fail("예외가 발생해야 합니다.");
        } catch (IllegalArgumentException e) {
            // 예외 발생 확인
        }
    }
}