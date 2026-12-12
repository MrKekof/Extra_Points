package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResultEnums;

public class WheelLogicImpl implements WheelLogic {

    private final WheelEntity wheelEntity;

    public WheelLogicImpl(WheelEntity wheelEntity) {
        this.wheelEntity =  wheelEntity;
    }

    @Override
    public GuessResultEnums processGuess(String input) {
        if (input == null) {
            return GuessResultEnums.INVALID_INPUT;
        }
        String trimmed = input.trim().toUpperCase();
        if (trimmed.isEmpty()){
            return GuessResultEnums.INVALID_INPUT;
        }
	    if (trimmed.length() == 1) {
            return guessLetter(trimmed.charAt(0));
        }
        return guessWord(trimmed);
    }


    @Override
    public GuessResultEnums guessLetter(char letter) {
        char upper = Character.toUpperCase(letter);
        if (isLikeASCIUpCase(upper)) {
            return GuessResultEnums.INVALID_INPUT;
        }

        if (wheelEntity.isLetterGuessed(upper)) {
            return GuessResultEnums.ALREADY_GUESSED;
        }

        wheelEntity.markLetterGuessed(upper);

        String secretWord = wheelEntity.getSecretWord();
        boolean[] revealed = wheelEntity.getRevealed();
        int newlyRevealed =  0;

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
            return wheelEntity.isWordFullyRevealed() ? GuessResultEnums.WIN : GuessResultEnums.CORRECT_LETTER;
        }

        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResultEnums.LOSE : GuessResultEnums.WRONG_LETTER;
    }

    @Override
    public GuessResultEnums guessWord(String word) {
        if (word == null) {
            return GuessResultEnums.INVALID_INPUT;
        }

        String upper = word.trim().toUpperCase();
        String secretWord = wheelEntity.getSecretWord();

        if (upper.length() != secretWord.length() ||  !isAllAsciiUppercaseLetters(upper)) {
            return GuessResultEnums.INVALID_INPUT;
        }

        if (wheelEntity.isWrongWordGuessed(upper)) {
            return GuessResultEnums.ALREADY_GUESSED;
        }

        if (upper.equals(secretWord)){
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
            return GuessResultEnums.WIN;
        }

        wheelEntity.recordWrongWord(upper);
        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResultEnums.LOSE : GuessResultEnums.WRONG_WORD;
    }


    private boolean isLikeASCIUpCase(char ch) {
        return ch < 'A' || ch > 'Z';
    }

    private boolean isAllAsciiUppercaseLetters(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (isLikeASCIUpCase(text.charAt(i))) {
                return false;
            }
        }
         return !text.isEmpty();
    }

}
