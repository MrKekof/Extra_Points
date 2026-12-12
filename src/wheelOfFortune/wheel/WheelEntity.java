package wheelOfFortune.wheel;

import wheelOfFortune.enums.WheelEnums;

import java.util.Random;

public class WheelEntity {

    public static final int MAX_WRONG_ATTEMPTS = 6;
    public static final int POINTS_PER_LETTER =  10;

    private static final String[] WORDS = buildWordsArray();

    private final Random random;

    private String secretWord;
    private String hint;
    private boolean[] revealed;
    private boolean[] guessedLetters;
    private String[] wrongWords;
    private int wrongWordsCount;
    private int remainingAttempts;
    private int score;
    private int totalScore;
      private int lastRevealedCount;
    private int lastPointsEarned;


    public WheelEntity() {
        this(new Random());
    }

    public WheelEntity(Random random) {
        this.random = random;
        initRandomWord();
    }

    public WheelEntity(String fixedWord) {
        this.random = new Random();
        initWord(fixedWord);
    }

    private static String[] buildWordsArray() {
        WheelEnums[] entries = WheelEnums.values();
        String[] result = new String[entries.length];
        for (int i = 0; i < entries.length;  i++) {
            result[i] = entries[i].name();
        }
        return result;
    }

    public void selectRandomWord() {
        initRandomWord();
    }

    private void initRandomWord() {
        int index = random.nextInt(WORDS.length);
        if (WORDS.length > 1 && WORDS[index].equals(this.secretWord)) {
            index = (index + 1 + random.nextInt(WORDS.length - 1)) % WORDS.length;
        }
         initWord(WORDS[index]);
    }

    public void restartRound() {
        this.totalScore -= this.score;
        initRandomWord();
    }

    public void loadWord(String word) {
        initWord(word);
    }

    private void initWord(String word) {
        if (word == null || word.trim().isEmpty()) {
            throw new IllegalArgumentException("Secret word cannot be null or empty.");
        }
        this.secretWord = word.trim().toUpperCase();
        this.hint = resolveHint(this.secretWord);
        this.revealed =  new boolean[this.secretWord.length()];
        this.guessedLetters = new boolean[26];
        this.wrongWords = new String[MAX_WRONG_ATTEMPTS];
        this.wrongWordsCount = 0;
        this.remainingAttempts = MAX_WRONG_ATTEMPTS;
        this.score = 0;
	    this.lastRevealedCount = 0;
        this.lastPointsEarned = 0;
    }

    private String resolveHint(String word) {
        try {
            return WheelEnums.valueOf(word).getDefinition();
        } catch (IllegalArgumentException e) {
            return "Uppercase English word (" + word.length() + " letters)";
        }
    }

    public void printState () {
        System.out.println("\n=== Score: " + score
                + " | Attempts left: " + remainingAttempts + " / " + MAX_WRONG_ATTEMPTS
                + " " + buildAttemptsBar()
                + " | Used: " + getGuessedLettersDisplay() + " ===");
        System.out.println("Word: " +  getMaskedWord());
    }

    private String buildAttemptsBar() {
        StringBuilder bar = new StringBuilder(MAX_WRONG_ATTEMPTS + 2);
        bar.append('[');
        for (int i = 0; i < MAX_WRONG_ATTEMPTS; i++) {
            bar.append(i < remainingAttempts ? '#' : '.');
        }
        bar.append(']');
        return bar.toString();
    }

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

    public String getGuessedLettersDisplay() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guessedLetters.length; i++){
            if (guessedLetters[i]) {
                if (!sb.isEmpty()) {
                    sb.append(", ");
                }
                sb.append((char) ('A' + i));
            }
        }
        return sb.isEmpty() ? "-" : sb.toString();
    }

    public boolean isWordFullyRevealed() {
        for (boolean isRevealed : revealed) {
            if (!isRevealed) {
                return false;
            }
        }
        return true;
    }

    public boolean isLetterGuessed(char letter) {
        return guessedLetters[letter - 'A'];
    }

    public void markLetterGuessed(char letter) {
         guessedLetters[letter - 'A'] = true;
    }

    public boolean isWrongWordGuessed(String word) {
        for (int i = 0; i < wrongWordsCount; i++) {
            if (wrongWords[i].equals(word)) {
                return true;
            }
        }
        return false;
    }

    public void recordWrongWord(String word) {
        if (wrongWordsCount < wrongWords.length) {
            wrongWords[wrongWordsCount++] = word;
        }
    }

    public void addScore(int points) {
        this.score += points;
        this.totalScore += points;
    }

    public void decrementAttempts() {
        if (this.remainingAttempts > 0) {
            this.remainingAttempts--;
        }
    }
	
    
    
    
    

    public static String[] getWords() {
        return WORDS.clone();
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
