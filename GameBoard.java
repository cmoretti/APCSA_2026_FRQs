/*
  Build: javac GameBoard
  Run: java -ea GameBoard
*/

public class GameBoard
{
    private Space[][] board =
        {
            {new Space("orange", 100),
             new Space("red", 100),
             new Space("blue", 500),
             new Space("green", 500),
             new Space("red", 100)},
            {new Space("red", 300),
             new Space("blue", 200),
             new Space("blue", 400),
             new Space("red", 100),
             new Space("green", 100)},
            {new Space("red", 200),
             new Space("red", 300),
             new Space("red", 100),
             new Space("red", 200),
             new Space("red", 200)},
            {new Space("green", 100),
             new Space("blue", 100),
             new Space("blue", 200),
             new Space("blue", 100),
             new Space("blue", 200)}
        };

    /**
     * Returns the point value of the row in board specified by the
     * parameter. The point value is the sum of the points in the row,
     * or two times the sum of the points in the row if all spaces in
     * the row are the same color.
     * Preconditions: No elements of board are null.
     * board has at least two rows and
     * at least two columns.
     * targetRow is a valid row index.
     */
    public int getPointsForRow(int targetRow)
    {
        int total = 0;
        String color = null;
        boolean allSame = true;

        for(Space s : board[targetRow]) {
            total += s.getPoints();
            if(color == null) color = s.getColor();
            if(!color.equals(s.getColor())) allSame = false;
        }
        if(allSame) total *= 2;
        return total;
    }

    public static void main(String[] args) {
        GameBoard g = new GameBoard();
        assert g.getPointsForRow(0) == 1300;
        assert g.getPointsForRow(2) == 2000;
    }

    private class Space
    {
        private String c;
        private int p;
        /**
         * Returns the color of the space
         */
        public String getColor()
        {
            return c;
        }
        /**
         * Returns the point value of the space
         */
        public int getPoints()
        {
            return p;
        }

        public Space(String color, int points) {
            c = color;
            p = points;
        }
    }
}
