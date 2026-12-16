package mazeExplorer.enums;

public enum MoveDefinition {


    W("up"),
    D("right"),
    S("down"),
    A("left");

    private final String definition;//name of directions

    MoveDefinition(String definition) {
        this.definition = definition;
    }

    public String getDefinition() {
        return definition;
    }
}
