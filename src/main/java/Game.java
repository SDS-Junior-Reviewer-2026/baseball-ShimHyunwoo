import java.util.Arrays;
import java.util.stream.IntStream;

public class Game {

    public String question;

    public GuessResult guess(String guessNumber) {
        assertIllegalArgument(guessNumber);

        if (isSolved(guessNumber)) {
            return getGuessResult();
        } else {
            return createUnsolvedResult(guessNumber);
        }
    }

    // ── Validation ──────────────────────────────────────────

    private void assertIllegalArgument(String guessNumber) {
        if (guessNumber == null) {
            throw new IllegalArgumentException();
        }

        if (guessNumber.length() != 3) {
            throw new IllegalArgumentException();
        }

        if (guessNumber.chars().anyMatch(number -> number < '0' || number > '9')) {
            throw new IllegalArgumentException(); // .chars() <IntStream>
        }

        if (isDuplicatedNumber(guessNumber)) {
            throw new IllegalArgumentException();
        }
    }

    private boolean isDuplicatedNumber(String guessNumber) {
        return guessNumber.charAt(0) == guessNumber.charAt(1)
                || guessNumber.charAt(0) == guessNumber.charAt(2)
                || guessNumber.charAt(1) == guessNumber.charAt(2);
    }

    // ── Game Logic ───────────────────────────────────────────

    private boolean isSolved(String guessNumber) {
        return guessNumber.equals(question);
    }

    private GuessResult getGuessResult() {
        return new GuessResult(true, 3, 0);
    }

    private GuessResult createUnsolvedResult(String guessNumber) {
        int strikes = (int) IntStream.range(0, question.length())
                .filter(i -> question.indexOf(guessNumber.charAt(i)) == i)
                .count();

        int balls = (int) IntStream.range(0, question.length())
                .filter(i -> {
                    int indexOf = question.indexOf(guessNumber.charAt(i));
                    return indexOf > -1 && indexOf != i;
                })
                .count();

        return new GuessResult(false, strikes, balls);
    }
}