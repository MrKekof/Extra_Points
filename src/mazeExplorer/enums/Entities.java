package mazeExplorer.enums;

//enum simvolov kotorye est na karte labirinta
public enum Entities {
    WALL('#'),
    PATH(' '),
    PLAYER('P'),
    EXIT('E');


    private final char definitions;

    //constr
    Entities(char definitions) {
        this.definitions = definitions;
    }


    //getter vozvrawaet simvol
    public char getDefinitions() {
        return definitions;
    }
}
