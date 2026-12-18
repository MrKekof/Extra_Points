package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResultEnums;

public interface WheelLogic {

    GuessResultEnums processGuess(String input);
    //describes if its word or letter

    GuessResultEnums guessLetter(char letter);
    //logic for 1 letter

    GuessResultEnums guessWord(String word);
    //logic for full word

}
