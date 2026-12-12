package wheelOfFortune.wheel;

import wheelOfFortune.enums.GuessResult;

public interface WheelLogic {

    GuessResult processGuess(String input);

    GuessResult  guessLetter(char letter);


    GuessResult guessWord(String word);
}
