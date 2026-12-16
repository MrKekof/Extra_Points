package wheelOfFortune.wheel;

import wheelOfFortune.enums.WheelEnums;

import java.util.Random;

public class WheelEntity {

    public static final int MAX_WRONG_ATTEMPTS = 6;//max kol-vo oshibok
    public static final int POINTS_PER_LETTER = 10;//o4ki za kajduyu bukvu

    private static final String[] WORDS = buildWordsArray();//massiv vseh slov iz enuma

    private final Random random;

    private String secretWord;//zagadannoe slovo
    private String hint;//podskazka
    private boolean[] revealed;//kakie pozicii uje otkryty
    private boolean[] guessedLetters;//massiv na 26 bukv kakie uje nazyvali
    private String[] wrongWords;//nevernye slova kotorye uje probovali
    private int wrongWordsCount;//s4et4ik nevernyh slov
    private int remainingAttempts;//skolko popytok ostalos
    private int score;//o4ki za tekushiy raund
    private int totalScore;//obshiy s4et za vse raundy
    private int lastRevealedCount;//skolko bukv otkryli za posledniy hod
    private int lastPointsEarned;//skolko o4kov dali za posledniy hod


    //default constr
    public WheelEntity() {
        this(new Random());
    }

    //constr s randomom
    public WheelEntity(Random random) {
        this.random = random;
        initRandomWord();
    }

    //constr dlya konkretnogo slova (udobno dlya testov)
    public WheelEntity(String fixedWord) {
        this.random = new Random();
        initWord(fixedWord);
    }


    // method to take values from enum and convert it to array of Str
    private static String[] buildWordsArray() {
        WheelEnums[] entries = WheelEnums.values();
        String[] result = new String[entries.length];
        for (int i = 0; i < entries.length; i++) {
            result[i] = entries[i].name();
        }
        return result;
    }


    //public obertka private method
    public void selectRandomWord() {
        initRandomWord();
    }

    //gives random word from static arr without repeating last word
    private void initRandomWord() {
        int index = random.nextInt(WORDS.length);
        if (WORDS.length > 1 && WORDS[index].equals(this.secretWord)) {
            //sdvig indeksa po krugu 4toby slovo ne povtoryalos podryad
            index = (index + 1 + random.nextInt(WORDS.length - 1)) % WORDS.length;
        }
        initWord(WORDS[index]);
    }

    //restarts round
    public void restartRound() {
        this.totalScore -= this.score;//ubiraet zarabotannye o4ki
        initRandomWord();//vyzyzvaet privatnyi method
    }

    //public obertka dlya zagruzki svoego slova
    public void loadWord(String word) {
        initWord(word);
    }


    //full initialization dosnt include reset game point
    private void initWord(String word) {
        //classic broder check
        if (word == null || word.trim().isEmpty()) {
            throw new IllegalArgumentException("Secret word cannot be null or empty.");
        }
        this.secretWord = word.trim().toUpperCase();//user input to upperCase
        this.hint = resolveHint(this.secretWord); //takes hints
        this.revealed = new boolean[this.secretWord.length()]; // arr of boolean flags by word.legth , apriori hidden with '_'
        this.guessedLetters = new boolean[26];// arr with English alphabet, marks which letter was entered
        this.wrongWords = new String[MAX_WRONG_ATTEMPTS];//arr for incorrect entered words
        this.wrongWordsCount = 0;//resets  wrong words count
        this.remainingAttempts = MAX_WRONG_ATTEMPTS;//resets to max attempts
        this.score = 0;//resets score
        this.lastRevealedCount = 0;//resets statistics of last move
        this.lastPointsEarned = 0;
    }

    //takes hints from enum and prints it
    private String resolveHint(String word) {
        try {
            return WheelEnums.valueOf(word).getDefinition();
        } catch (IllegalArgumentException e) {
            return "Uppercase English word (" + word.length() + " letters)";
        }
    }

    // Prints state of the game
    public void printState() {
        System.out.println("\n=== Score: " + score
                + " | Attempts left: " + remainingAttempts + " / " + MAX_WRONG_ATTEMPTS
                + " " + buildAttemptsBar()
                + " | Used: " + getGuessedLettersDisplay() + " ===");
        System.out.println("Word: " + getMaskedWord());
    }

    //health of attempts[####..]
    private String buildAttemptsBar() {
        StringBuilder bar = new StringBuilder(MAX_WRONG_ATTEMPTS + 2);
        bar.append('[');
        for (int i = 0; i < MAX_WRONG_ATTEMPTS; i++) {
            bar.append(i < remainingAttempts ? '#' : '.');
        }
        bar.append(']');
        return bar.toString();
    }

    //builds word with ' '
    public String getMaskedWord() {
        StringBuilder sb = new StringBuilder(secretWord.length() * 2);
        for (int i = 0; i < secretWord.length(); i++) {
            sb.append(revealed[i] ? secretWord.charAt(i) : '_');
            if (i + 1 < secretWord.length()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    //shows list of guessed letters
    public String getGuessedLettersDisplay() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guessedLetters.length; i++) {
            if (guessedLetters[i]) {
                if (!sb.isEmpty()) {
                    sb.append(", ");
                }
                sb.append((char) ('A' + i));//perevod indeksa obratno v char bukvu
            }
        }
        return sb.isEmpty() ? "-" : sb.toString();
    }

    //checks if word fully guessed
    public boolean isWordFullyRevealed() {
        for (boolean isRevealed : revealed) {
            if (!isRevealed) {
                return false;
            }
        }
        return true;
    }

    //checks if this letter was already entered by user
    public boolean isLetterGuessed(char letter) {
        return guessedLetters[letter - 'A'];
    }

    //records guessed letter
    public void markLetterGuessed(char letter) {
        guessedLetters[letter - 'A'] = true;
    }

    //checks if this incorrect words was typed before
    public boolean isWrongWordGuessed(String word) {
        for (int i = 0; i < wrongWordsCount; i++) {
            if (wrongWords[i].equals(word)) {
                return true;
            }
        }
        return false;
    }

    //records incorrect words 4tob not penalty for this
    public void recordWrongWord(String word) {
        if (wrongWordsCount < wrongWords.length) {
            wrongWords[wrongWordsCount++] = word;
        }
    }

    //adds score
    public void addScore(int points) {
        this.score += points;
        this.totalScore += points;
    }

    //decrements attempts
    public void decrementAttempts() {
        if (this.remainingAttempts > 0) {
            this.remainingAttempts--;
        }
    }


    //getters and setters

    public static String[] getWords() {
        return WORDS.clone();//vozvrawaet kopiyu massiva
    }

    public String getSecretWord() {
        return secretWord;
    }

    public String getHint() {
        return hint;
    }

    public boolean[] getRevealed() {
        return revealed;
    }

    public int getRemainingAttempts() {
        return remainingAttempts;
    }

    public int getScore() {
        return score;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getLastRevealedCount() {
        return lastRevealedCount;
    }

    public void setLastRevealedCount(int lastRevealedCount) {
        this.lastRevealedCount = lastRevealedCount;
    }

    public int getLastPointsEarned() {
        return lastPointsEarned;
    }

    public void setLastPointsEarned(int lastPointsEarned) {
        this.lastPointsEarned = lastPointsEarned;
    }
}
