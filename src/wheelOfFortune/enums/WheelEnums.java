package wheelOfFortune.enums;

public enum WheelEnums {


    JAVA("What we love?"),
    ARRAY("Fixed-size sequential collection of elements of the same type"),
    METHOD("Reusable block of code that performs a specific action"),
    STRING("Immutable sequence of characters in Java"),
    SCANNER("Standard Java utility class used to read console input"),
    BOOLEAN("Primitive data type with only true or false values"),
    VARIABLE("Named container in memory that holds a value"),
    COMPILER("Tool that translates Java source code into bytecode");


    private final String definition;

    WheelEnums(String definition) {
         this.definition = definition;
    }


    public String getDefinition() {
        return definition;
    }
}
