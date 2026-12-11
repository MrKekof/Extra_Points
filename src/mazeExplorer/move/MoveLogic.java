package mazeExplorer.move;

import mazeExplorer.enums.MoveResult;

public interface MoveLogic {
    MoveResult right();

    MoveResult left();

    MoveResult down();

    MoveResult up();
}
