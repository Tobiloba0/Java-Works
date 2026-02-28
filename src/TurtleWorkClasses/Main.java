package TurtleWorkClasses;

public class Main {
    public static void main(String[] args) {
        SketchPad pad = new SketchPad(20, 20);
        Turtle turtle = new Turtle();

        turtle.setPenState(PenState.DOWN);
        turtle.move(5, pad);


        turtle.turnRight();
        turtle.move(4, pad);

        printFloor(pad);

        System.out.println(turtle.getDirection());

    }

    private static void printFloor(SketchPad pad) {
        int[][] floor = pad.getFloor();

        for(int[] row : floor){
            for(int cell : row){
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}