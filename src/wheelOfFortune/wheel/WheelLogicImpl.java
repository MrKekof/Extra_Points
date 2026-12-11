package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResult;

public class WheelLogicImpl implements WheelLogic {

    private final WheelEntity wheelEntity;

    public WheelLogicImpl(WheelEntity wheelEntity) {
        this.wheelEntity = wheelEntity;
    }

    @Override
    public GuessResult processGuess(String input) {
        if (input == null) {
            return GuessResult.INVALID_INPUT;
        }
        String trimmed = input.trim().toUpperCase();
        if (trimmed.isEmpty()) {
            return GuessResult.INVALID_INPUT;
        }
        if (trimmed.length() == 1) {
            return guessLetter(trimmed.charAt(0));
        }
        return guessWord(trimmed);
    }

    @Override
    public GuessResult guessLetter(char letter) {
        char upper = Character.toUpperCase(letter);
        if (!isAsciiUppercaseLetter(upper)) {
            return GuessResult.INVALID_INPUT;
        }

        if (wheelEntity.isLetterGuessed(upper)) {
            return GuessResult.ALREADY_GUESSED;
        }

        wheelEntity.markLetterGuessed(upper);

        String secretWord = wheelEntity.getSecretWord();
        boolean[] revealed = wheelEntity.getRevealed();
        int newlyRevealed = 0;

        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == upper && !revealed[i]) {
                revealed[i] = true;
                newlyRevealed++;
            }
        }

        if (newlyRevealed > 0) {
            int points = newlyRevealed * WheelEntity.POINTS_PER_LETTER;
            wheelEntity.addScore(points);
            wheelEntity.setLastRevealedCount(newlyRevealed);
            wheelEntity.setLastPointsEarned(points);
            return wheelEntity.isWordFullyRevealed() ? GuessResult.WIN : GuessResult.CORRECT_LETTER;
        }

        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResult.LOSE : GuessResult.WRONG_LETTER;
    }

    @Override
    public GuessResult guessWord(String word) {
        if (word == null) {
            return GuessResult.INVALID_INPUT;
        }

        String upper = word.trim().toUpperCase();
        String secretWord = wheelEntity.getSecretWord();

        if (upper.length() != secretWord.length() || !isAllAsciiUppercaseLetters(upper)) {
            return GuessResult.INVALID_INPUT;
        }

        if (wheelEntity.isWrongWordGuessed(upper)) {
            return GuessResult.ALREADY_GUESSED;
        }

        if (upper.equals(secretWord)) {
            boolean[] revealed = wheelEntity.getRevealed();
            int newlyRevealed = 0;
            for (int i = 0; i < revealed.length; i++) {
                if (!revealed[i]) {
                    revealed[i] = true;
                    newlyRevealed++;
                }
            }
            int points = newlyRevealed * WheelEntity.POINTS_PER_LETTER;
            wheelEntity.addScore(points);
            wheelEntity.setLastRevealedCount(newlyRevealed);
            wheelEntity.setLastPointsEarned(points);
            return GuessResult.WIN;
        }

        wheelEntity.recordWrongWord(upper);
        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResult.LOSE : GuessResult.WRONG_WORD;
    }

    private boolean isAsciiUppercaseLetter(char ch) {
        return ch >= 'A' && ch <= 'Z';
    }

    private boolean isAllAsciiUppercaseLetters(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (!isAsciiUppercaseLetter(text.charAt(i))) {
                return false;
            }
        }
        return !text.isEmpty();
    }
}
