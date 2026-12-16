package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResultEnums;

//realisation of businnes logic
public class WheelLogicImpl implements WheelLogic {

    private final WheelEntity wheelEntity;//ssylka na sostoyanie igry

    public WheelLogicImpl(WheelEntity wheelEntity) {
        this.wheelEntity =  wheelEntity;
    }

    //handles input and decides what to call full word or 1 letter
    @Override
    public GuessResultEnums processGuess(String input) {
        //border check
        if (input == null) {
            return GuessResultEnums.INVALID_INPUT;
        }
        String trimmed = input.trim().toUpperCase();
        if (trimmed.isEmpty()){
            return GuessResultEnums.INVALID_INPUT;
        }
        //if inputs length is 1 call guessLetter
	    if (trimmed.length() == 1) {
            return guessLetter(trimmed.charAt(0));
        }
        //or calls guessWord
        return guessWord(trimmed);
    }


    //checking one letter
    @Override
    public GuessResultEnums guessLetter(char letter) {
        char upper = Character.toUpperCase(letter);
       //border check to be sure that letter between a-z
        if (isLikeASCIUpCase(upper)) {
            return GuessResultEnums.INVALID_INPUT;
        }

        //if letter was entered
        if (wheelEntity.isLetterGuessed(upper)) {
            return GuessResultEnums.ALREADY_GUESSED;
        }

        wheelEntity.markLetterGuessed(upper);// fills letter

        String secretWord = wheelEntity.getSecretWord();
        boolean[] revealed = wheelEntity.getRevealed();
        int newlyRevealed =  0;//skolko bukv otkryli za etot hod

        //check which letter was guessed correctly
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == upper && !revealed[i]) {
                revealed[i] = true;
                 newlyRevealed++;
            }
        }
	
        //gives points if guessed correctly

        if (newlyRevealed > 0) {
            int points = newlyRevealed * WheelEntity.POINTS_PER_LETTER;
            wheelEntity.addScore(points);
            wheelEntity.setLastRevealedCount(newlyRevealed);
            wheelEntity.setLastPointsEarned(points);

            if (wheelEntity.isWordFullyRevealed()) {
                return GuessResultEnums.WIN;
            } else {
                return GuessResultEnums.CORRECT_LETTER;
            }
        }
        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResultEnums.LOSE : GuessResultEnums.WRONG_LETTER;
    }

    //method to handle when user entering full word
    @Override
    public GuessResultEnums guessWord(String word) {
        if (word == null) {
            return GuessResultEnums.INVALID_INPUT;
        }

        String upper = word.trim().toUpperCase();
        String secretWord = wheelEntity.getSecretWord();

        //check if length  equal to input
        if (upper.length() != secretWord.length() ||  !isAllAsciiUppercaseLetters(upper)) {
            return GuessResultEnums.INVALID_INPUT;
        }

        //check if
        if (wheelEntity.isWrongWordGuessed(upper)) {
            return GuessResultEnums.ALREADY_GUESSED;
        }

        //esli ugadal vse slovo srazu
        if (upper.equals(secretWord)){
            boolean[] revealed = wheelEntity.getRevealed();
            int newlyRevealed = 0;
            //otkryvaem ostavshiesya zakrytye bukvy 4toby na4islit za nih o4ki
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

        //esli ne ugadal - sohranyaem nevernoe slovo i minus jizn
        wheelEntity.recordWrongWord(upper);
        wheelEntity.decrementAttempts();
        wheelEntity.setLastRevealedCount(0);
        wheelEntity.setLastPointsEarned(0);
        return wheelEntity.getRemainingAttempts() == 0 ? GuessResultEnums.LOSE : GuessResultEnums.WRONG_WORD;
    }


    //returns true esli simvol NE angliyskaya zaglavnaya bukva
    private boolean isLikeASCIUpCase(char ch) {
        return ch < 'A' || ch > 'Z';
    }

    //proveryaet 4to vsya stroka sostoit tolko iz A-Z
    private boolean isAllAsciiUppercaseLetters(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (isLikeASCIUpCase(text.charAt(i))) {
                return false;
            }
        }
         return !text.isEmpty();
    }

}
