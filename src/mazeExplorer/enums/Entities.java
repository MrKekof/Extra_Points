package mazeExplorer.enums;

public enum Entities {
    WALL('#'),
    PATH(' '),
    PLAYER('P'),
    EXIT('E');


    private final char definitions;

    Entities(char definitions) {
        this.definitions = definitions;
    }


    public char getDefinitions() {
        return definitions;
    }
}
