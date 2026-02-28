import TurtleWorkClasses.Direction;
import TurtleWorkClasses.PenState;
import TurtleWorkClasses.SketchPad;
import TurtleWorkClasses.Turtle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TurtleTest {
    Turtle myTurtle;

    @BeforeEach
    void startUp(){
        myTurtle = new Turtle();
    }

    @Test
    void testThatMyTurtleIsFacingEastAtCreationAndPenIsUpInDirection0(){
        assertEquals(PenState.UP, myTurtle.getPenState());
    }
   @Test
   void testThatTurtleIsFacingEastAtCreaTion(){
      assertEquals(Direction.EAST, myTurtle.getDirection());
   }
    @Test
    void testThatTurtlePositionIsZeroZeroAtCreation(){
        assertEquals(0, myTurtle.getPosition().getRow());
        assertEquals(0, myTurtle.getPosition().getColumn());
    }
@Test
    void testTurtleTurnRightFromEastShouldFaceSouth(){
        myTurtle.turnRight();
        assertEquals(Direction.SOUTH, myTurtle.getDirection());
}
@Test
    void testTurtleTurnLeftFromEastItShouldBeNorth(){
        myTurtle.turnLeft();
        assertEquals(Direction.NORTH, myTurtle.getDirection());
}
@Test
    void testTurtleTurnAllRoundToTheRight(){
    myTurtle.turnRight();
    myTurtle.turnRight();
    myTurtle.turnRight();
    myTurtle.turnRight();
    assertEquals(Direction.EAST, myTurtle.getDirection());

}
    @Test
    void testTurtleTurnAllRoundToTheLeft(){
        myTurtle.turnLeft();
        myTurtle.turnLeft();
        myTurtle.turnLeft();
        myTurtle.turnLeft();
        assertEquals(Direction.EAST, myTurtle.getDirection());

    }

    @Test
    void testTurtleMoveFiveStepsFromItsOriginWhenPenIsUp(){
        SketchPad pad = new SketchPad(20, 20);
        myTurtle.move(5, pad);
        assertEquals(0, myTurtle.getPosition().getRow());
        assertEquals(5, myTurtle.getPosition().getColumn());

    }
    @Test
    void testTurtleTurnsRightAfterMoving(){
        SketchPad pad = new SketchPad(20, 20);
        myTurtle.turnRight();
        myTurtle.move(5, pad);
        assertEquals(0, myTurtle.getPosition().getColumn());
        assertEquals(5, myTurtle.getPosition().getRow());
    }
    @Test
    void testTurtleMovesWithPenDownMarksSketchPad(){
        SketchPad pad = new SketchPad(20,20);
        myTurtle.setPenState(PenState.DOWN);
        myTurtle.move(5,pad);
        assertEquals(1, pad.getFloor()[0][0]);
    }

    @Test
    void testTurtleMovesWithPenDownMarksSketchPadWith(){
        SketchPad pad = new SketchPad(20,20);
        myTurtle.setPenState(PenState.DOWN);

        myTurtle.move(5, pad);

        int[][] floor = pad.getFloor();
        assertEquals(1, floor[0][0]);
        assertEquals(1, floor[0][1]);
        assertEquals(1, floor[0][2]);

    }
    @Test
    void testTurtleMoveForwardWhenFacingSouth(){
        SketchPad pad = new SketchPad(20,20);
        myTurtle.setPenState(PenState.DOWN);
        myTurtle.turnRight();
        myTurtle.move(5,pad);
        assertEquals(1, pad.getFloor()[4][0]);
    }
    @Test
    void testTurtleMoveForwardWhenFacingEastTurnSouthThenMove(){
        SketchPad pad = new SketchPad(20,20);
        myTurtle.setPenState(PenState.DOWN);
        myTurtle.move(5,pad);
        myTurtle.turnRight();
        myTurtle.move(5,pad);

        assertEquals(1, pad.getFloor()[4][5]);
    }


}
