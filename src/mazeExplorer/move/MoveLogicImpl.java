package mazeExplorer.move;

import mazeExplorer.enums.Entities;
import mazeExplorer.enums.MoveResult;

//impl of interface
public class MoveLogicImpl implements MoveLogic {

    private final MazeEntity mazeEntity;//sostoyanie karty

    public MoveLogicImpl(MazeEntity mazeEntity) {
        this.mazeEntity = mazeEntity;
    }

    @Override
    public MoveResult right() {
        return move(0, 1);//sdvig by column+1
    }

    @Override
    public MoveResult left() {
        return move(0, -1);//sdvig by column -1
    }

    @Override
    public MoveResult down() {
        return move(1, 0);//sdvig by row +1
    }

    @Override
    public MoveResult up() {
        return move(-1, 0);//sdvig by row -1
    }

    //root method for moves
    private MoveResult move(int deltaI, int deltaJ) {
        int currentI = mazeEntity.getPositionOfPlayerI();
        int currentJ = mazeEntity.getPositionOfPlayerJ();
        int nextI = currentI + deltaI;//new row
        int nextJ = currentJ + deltaJ;//new col

        //checks if PlayerPos in borders of maze
        if (nextI < 0 || nextI >= mazeEntity.getRows()
                || nextJ < 0 || nextJ >= mazeEntity.getCols()) {
            return MoveResult.BLOCKED;
        }

        char[][] maze = mazeEntity.getMaze();
        char targetCell = maze[nextI][nextJ];
        //border check for border
        if (targetCell == Entities.WALL.getDefinitions()) {
            return MoveResult.BLOCKED;
        }

        //checkin if its exit
        boolean reachedExit = targetCell == Entities.EXIT.getDefinitions()
                || (nextI == mazeEntity.getPositionOfExitI()
                && nextJ == mazeEntity.getPositionOfExitJ());

        //makin old cell void and on new set 'P'
        maze[currentI][currentJ] = Entities.PATH.getDefinitions();
        maze[nextI][nextJ] = Entities.PLAYER.getDefinitions();
        mazeEntity.setPositionOfPlayerI(nextI);
        mazeEntity.setPositionOfPlayerJ(nextJ);
        mazeEntity.incrementSteps();//+1 shag


        if (reachedExit) {
            return MoveResult.EXIT_REACHED;
        } else {
            return MoveResult.MOVED;
        }
    }
}
