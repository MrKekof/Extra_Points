package mazeExplorer.move;

import mazeExplorer.enums.Entities;
import mazeExplorer.enums.MoveResult;

public class MoveLogicImpl implements MoveLogic {

    private final MazeEntity mazeEntity;

    public MoveLogicImpl(MazeEntity mazeEntity) {
        this.mazeEntity = mazeEntity;
    }

    @Override
    public MoveResult right() {
        return move(0, 1);
    }

    @Override
    public MoveResult left() {
        return move(0, -1);
    }

    @Override
    public MoveResult down() {
        return move(1, 0);
    }

    @Override
    public MoveResult up() {
        return move(-1, 0);
    }

    private MoveResult move(int deltaI, int deltaJ) {
        int currentI = mazeEntity.getPositionOfPlayerI();
        int currentJ = mazeEntity.getPositionOfPlayerJ();
        int nextI = currentI + deltaI;
        int nextJ = currentJ + deltaJ;

        if (nextI < 0 || nextI >= mazeEntity.getRows()
                || nextJ < 0 || nextJ >= mazeEntity.getCols()) {
            return MoveResult.BLOCKED;
        }

        char[][] maze = mazeEntity.getMaze();
        char targetCell = maze[nextI][nextJ];
        if (targetCell == Entities.WALL.getDefinitions()) {
            return MoveResult.BLOCKED;
        }

        boolean reachedExit = targetCell == Entities.EXIT.getDefinitions()
                || (nextI == mazeEntity.getPositionOfExitI()
                && nextJ == mazeEntity.getPositionOfExitJ());

        maze[currentI][currentJ] = Entities.PATH.getDefinitions();
        maze[nextI][nextJ] = Entities.PLAYER.getDefinitions();
        mazeEntity.setPositionOfPlayerI(nextI);
        mazeEntity.setPositionOfPlayerJ(nextJ);
        mazeEntity.incrementSteps();

        return reachedExit ? MoveResult.EXIT_REACHED : MoveResult.MOVED;
    }
}
