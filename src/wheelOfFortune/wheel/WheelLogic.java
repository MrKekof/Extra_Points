package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResultEnums;

public interface WheelLogic {

    GuessResultEnums processGuess(String input);

    GuessResultEnums guessLetter(char letter);


    GuessResultEnums guessWord(String word);
}
