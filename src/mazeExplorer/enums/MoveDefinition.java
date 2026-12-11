package mazeExplorer.enums;

public enum MoveDefinition {


    W("up"),
    D("right"),
    S("down"),
    A("left");

    private final String definition;

    MoveDefinition(String definition) {
        this.definition = definition;
    }

    public String getDefinition() {
        return definition;
    }
}
