package mazeExplorer.move;

import mazeExplorer.enums.MoveResult;

//givin base contract of moves
public interface MoveLogic {
    MoveResult right();

    MoveResult left();

    MoveResult down();

    MoveResult up();
}
