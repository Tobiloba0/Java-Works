package TurtleWorkClasses;

public class SketchPad {
    private int[][] floor;

    public SketchPad(int row, int column){
        floor = new int[row][column];
    }

    public int[][] getFloor(){
        return floor;
    }

    public void markPosition(int row, int column){
        floor[row][column] = 1;
    }


}
