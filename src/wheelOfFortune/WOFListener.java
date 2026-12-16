package wheelOfFortune;

import wheelOfFortune.enums.GuessResultEnums;
import wheelOfFortune.wheel.WheelEntity;
import wheelOfFortune.wheel.WheelLogic;
import wheelOfFortune.wheel.WheelLogicImpl;

import java.util.Scanner;

public class WOFListener {

    private final Scanner sc;
    private final WheelEntity wheelEntity;
    private final WheelLogic wheelLogic;
    private static WOFListener instance;

    //constr that creates impl of wheelLogic
    public WOFListener(Scanner sc, WheelEntity wheelEntity) {
        this(sc, wheelEntity, new WheelLogicImpl(wheelEntity));
    }

    //full construct
    public WOFListener(Scanner sc, WheelEntity wheelEntity, WheelLogic wheelLogic) {
        this.sc = sc;
        this.wheelEntity = wheelEntity;
         this.wheelLogic = wheelLogic;
    }

    //singleton without params
    public static WOFListener getInstance() {
        if (instance == null) {
            instance = getInstance(new Scanner(System.in));
        }
        return instance;
    }

    //singleton s obshim scannerom (sohranyaet totalScore mejdu vyhodami v menu)
    public static WOFListener getInstance(Scanner sc) {
        if (instance == null){
            WheelEntity entity = new WheelEntity();
            instance = new WOFListener(sc, entity, new WheelLogicImpl(entity));
        }
        return instance;
    }

    //obertka to start listening
    public void wheelListen (){
        listen();
    }

    //main game loop
    public void listen() {
// if last round ended choosing new word
        if (wheelEntity.isWordFullyRevealed() || wheelEntity.getRemainingAttempts() == 0) {
            wheelEntity.selectRandomWord();
        }
        printBanner();
        printHelp();

        while (true){
            wheelEntity.printState();//pe4ataem o4ki i masku slova
            System.out.print("\nGuess (A-Z or full word | /hint, /r-restart, /h-help, /q-quit): ");
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }
	
            String rawInput =  sc.nextLine().trim();
            String command = rawInput.toUpperCase();

            //listening to user input
            switch (command){
                case "" -> System.out.println("Empty input. Enter a letter A-Z or full word (score and attempts unchanged).");

                case "/Q", "/QUIT" -> {
                    System.out.println("U r leaving Wheel Of Fortune");
                    return;
                }
                case "/R", "/RESTART" -> {
                    wheelEntity.restartRound();//sbros tekushego raunda
                    System.out.println("New round started with a new secret word.");
                }
                case "/H", "/HELP" ->
                        printHelp();

                case "/HINT" ->
                        System.out.println("Hint: " + wheelEntity.getHint());
                default -> {
                    if (command.startsWith("/")) {
                        System.out.println("Unknown command. Available commands: /hint, /r, /h, /q.");
                    } else if (!handleGuess(command)) {
                        return;//esli igrok vybral N posle konca raunda vyhodim v menu
                    }
                }
            }
        }
    }


    //handles if user entered word or letter
    private boolean handleGuess(String guess) {
        GuessResultEnums result = wheelLogic.processGuess(guess);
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
            case WIN ->  handleRoundEnd(true);//pobeda
            case LOSE -> handleRoundEnd(false);//porajenie
        };
    }

    //vyvodit itogi raunda i sprawivaet igrat li eshe
    private boolean handleRoundEnd(boolean won) {
        if (won) {
            System.out.println("Correct!  " + wheelEntity.getLastRevealedCount()
                    + " letter(s) (+" + wheelEntity.getLastPointsEarned() + " points).");
        }
        wheelEntity.printState();
	
        System.out.println("\n==============================");
        if (won) {
            System.out.println("  YOU WIN!");
        } else {
            System.out.println("     OUT OF ATTEMPTS! GAME OVER!");
        }
        System.out.println("Word:        " + wheelEntity.getSecretWord());
        System.out.println("Round score: " + wheelEntity.getScore());
        System.out.println("Total score: " + wheelEntity.getTotalScore());
        System.out.println("==============================");

        System.out.print("\nPlay again? (Y/N): ");
        if (!sc.hasNextLine()) {
            return false;
        }

        String answer = sc.nextLine().trim().toUpperCase();
        //esli Y to berem novoe slovo i prodoljaem
        if ("Y".equals(answer) || "YES".equals(answer)) {
            wheelEntity.selectRandomWord();
            System.out.println("Starting a new round...");
            return true;
        }
        System.out.println("Thanks for playing Wheel of Fortune!");
        return false;
    }


    //pe4ataet zagolovok
    private void printBanner() {
        System.out.println("==============================");
        System.out.println("       WHEEL OF FORTUNE");
        System.out.println("==============================");
    }

    //pe4ataet pravila i komandy
    private void printHelp() {
        System.out.println("Rules:    +10 pts per revealed letter, 6 wrong attempts allowed");
        System.out.println("Guesses:  Type a single letter (A-Z) or guess the full word at once");
        System.out.println("Commands: /hint (show clue), /r (restart round), /h (help), /q (quit)");
    }
}
