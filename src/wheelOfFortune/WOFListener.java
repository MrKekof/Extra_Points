package wheelOfFortune;

import wheelOfFortune.enums.GuessResult;
import wheelOfFortune.wheel.WheelEntity;
import wheelOfFortune.wheel.WheelLogic;
import wheelOfFortune.wheel.WheelLogicImpl;

import java.util.Scanner;

public class WOFListener {

    private final Scanner sc;
    private final WheelEntity wheelEntity;
    private final WheelLogic wheelLogic;
    private static WOFListener instance;

    public WOFListener(Scanner sc, WheelEntity wheelEntity) {
        this(sc, wheelEntity, new WheelLogicImpl(wheelEntity));
    }

    public WOFListener(Scanner sc, WheelEntity wheelEntity, WheelLogic wheelLogic) {
        this.sc = sc;
        this.wheelEntity = wheelEntity;
        this.wheelLogic = wheelLogic;
    }

    public static WOFListener getInstance() {
        if (instance == null) {
            instance = getInstance(new Scanner(System.in));
        }
        return instance;
    }

    public static WOFListener getInstance(Scanner sc) {
        if (instance == null) {
            WheelEntity entity = new WheelEntity();
            instance = new WOFListener(sc, entity, new WheelLogicImpl(entity));
        }
        return instance;
    }

    public void wheelListen() {
        listen();
    }

    public void listen() {
        if (wheelEntity.isWordFullyRevealed() || wheelEntity.getRemainingAttempts() == 0) {
            wheelEntity.selectRandomWord();
        }
        printBanner();
        printHelp();

        while (true) {
            wheelEntity.printState();
            System.out.print("\nGuess (A-Z or full word | /hint, /r-restart, /h-help, /q-quit): ");
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }

            String rawInput = sc.nextLine().trim();
            String command = rawInput.toUpperCase();

            switch (command) {
                case "" -> System.out.println("Empty input. Enter a letter A-Z or full word (score and attempts unchanged).");
                case "/Q", "/QUIT" -> {
                    System.out.println("Thanks for playing Wheel of Fortune! Goodbye.");
                    return;
                }
                case "/R", "/RESTART" -> {
                    wheelEntity.restartRound();
                    System.out.println("New round started with a new secret word.");
                }
                case "/H", "/HELP" -> printHelp();
                case "/HINT" -> System.out.println("Hint: " + wheelEntity.getHint());
                default -> {
                    if (command.startsWith("/")) {
                        System.out.println("Unknown command. Available commands: /hint, /r, /h, /q.");
                    } else if (!handleGuess(command)) {
                        return;
                    }
                }
            }
        }
    }

    private boolean handleGuess(String guess) {
        GuessResult result = wheelLogic.processGuess(guess);
        return switch (result) {
            case CORRECT_LETTER -> {
                System.out.println("Correct! Revealed " + wheelEntity.getLastRevealedCount()
                        + " letter(s) (+" + wheelEntity.getLastPointsEarned() + " points).");
                System.out.println("Score: " + wheelEntity.getScore());
                yield true;
            }
            case WRONG_LETTER -> {
                System.out.println("Wrong! Letter '" + guess + "' is not in the word. Remaining attempts: "
                        + wheelEntity.getRemainingAttempts());
                yield true;
            }
            case WRONG_WORD -> {
                System.out.println("Wrong full-word guess '" + guess + "'! Remaining attempts: "
                        + wheelEntity.getRemainingAttempts());
                yield true;
            }
            case ALREADY_GUESSED -> {
                System.out.println("Repeated guess rejected! '" + guess
                        + "' was already guessed (score and attempts unchanged).");
                yield true;
            }
            case INVALID_INPUT -> {
                System.out.println("Invalid guess rejected! Enter one letter A-Z or a "
                        + wheelEntity.getSecretWord().length()
                        + "-letter word (score and attempts unchanged).");
                yield true;
            }
            case WIN -> handleRoundEnd(true);
            case LOSE -> handleRoundEnd(false);
        };
    }

    private boolean handleRoundEnd(boolean won) {
        if (won) {
            System.out.println("Correct! Revealed " + wheelEntity.getLastRevealedCount()
                    + " letter(s) (+" + wheelEntity.getLastPointsEarned() + " points).");
        }
        wheelEntity.printState();

        System.out.println("\n==============================");
        if (won) {
            System.out.println("   CONGRATULATIONS! YOU WIN!");
        } else {
            System.out.println("   GAME OVER! OUT OF ATTEMPTS!");
        }
        System.out.println("   Word:        " + wheelEntity.getSecretWord());
        System.out.println("   Round score: " + wheelEntity.getScore());
        System.out.println("   Total score: " + wheelEntity.getTotalScore());
        System.out.println("==============================");

        System.out.print("\nPlay again? (Y/N): ");
        if (!sc.hasNextLine()) {
            return false;
        }

        String answer = sc.nextLine().trim().toUpperCase();
        if ("Y".equals(answer) || "YES".equals(answer)) {
            wheelEntity.selectRandomWord();
            System.out.println("Starting a new round...");
            return true;
        }
        System.out.println("Thanks for playing Wheel of Fortune!");
        return false;
    }

    private void printBanner() {
        System.out.println("==============================");
        System.out.println("       WHEEL OF FORTUNE");
        System.out.println("==============================");
    }

    private void printHelp() {
        System.out.println("Rules:    Guess the hidden uppercase word (+10 pts per revealed letter, 6 wrong attempts allowed).");
        System.out.println("Guesses:  Type a single letter (A-Z) or guess the full word at once.");
        System.out.println("Commands: /hint (show clue), /r (restart round), /h (help), /q (quit)");
    }
}
