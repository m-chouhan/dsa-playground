import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Snake game logic. This is the ONLY file you need to edit.
 * Compile and run:   javac *.java     then     java Play
 *
 * Rules
 * - The board has `rows` rows and `cols` columns. Row 0 is the top, column 0 is the left.
 * - The snake starts at (0, 0) with length 1 and score 0.
 * - move(direction): direction is 'U', 'D', 'L' or 'R'.
 *     1. Work out the new head cell.
 *     2. If it is outside the board, or on a cell the snake already occupies (the tail's cell counts too),
 *        the game is over: return -1.
 *     3. Otherwise add the new head. If it is on food, eat it: the score goes up
 *        by 10 and the snake grows (keep the tail). If not, remove the tail.
 *     4. Return the score.
 * - getBody(): return the snake's cells as a list of {row, col}, head first.
 *
 * Hint: an ArrayDeque is perfect for the body (addFirst the head, removeLast the tail),
 * and a HashSet makes "did I hit myself?" fast. A cell (r, c) fits in one int as r * cols + c.
 */
public class SnakeGame {
    // ==========================================
    // TODO: add your fields here (board size, body, occupied cells, food, score)
    // ==========================================

    public SnakeGame(int rows, int cols, int[][] food) {
        // food[i] is {row, col}
        // ==========================================
        // TODO: set up the board size, the snake's body, the food and the score
        // ==========================================
    }

    public int move(char direction) {
        // ==========================================
        // TODO: move the snake one cell.
        // Return the score, or -1 if the game is over.
        // ==========================================
        return 0;
    }

    public List<int[]> getBody() {
        // ==========================================
        // TODO: return the snake's cells, head first
        // ==========================================
        List<int[]> body = new ArrayList<>();
        body.add(new int[]{0, 0});
        return body;
    }
}
