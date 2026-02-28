package TurtleWorkClasses;

public class Turtle {
    private Position position;
    private PenState penstate;
    private Direction direction;

    public Turtle(){
        position = new Position(0, 0);
        penstate = PenState.UP;
        direction = Direction.EAST;

    }

    public Position getPosition() {
        return position;
    }

    public Enum getPenState() {
        return penstate;
    }

    public void setPenState(PenState penstate) {
        this.penstate = penstate;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void turnRight() {
        switch (direction){
            case EAST -> direction = Direction.SOUTH;
            case SOUTH -> direction = Direction.WEST;
            case WEST -> direction = Direction.NORTH;
            case NORTH -> direction = Direction.EAST;
        }

    }

    public void turnLeft() {
        switch (direction){
            case EAST -> direction = Direction.NORTH;
            case NORTH -> direction = Direction.WEST;
            case WEST -> direction = Direction.SOUTH;
            case SOUTH -> direction = Direction.EAST;
        }
    }

    public void move(int steps, SketchPad pad) {
        for(int index = 0; index < steps; index++) {
            if (penstate == PenState.DOWN) {
                pad.markPosition(position.getRow(), position.getColumn());
            }
            switch (direction) {
                case EAST -> position.setColumn(position.getColumn() + 1);
                case WEST -> position.setColumn(position.getColumn() - 1);
                case NORTH -> position.setRow(position.getRow() - 1);
                case SOUTH -> position.setRow(position.getRow() + 1);
            }
        }
    }

}
