"""
Snake game logic. This is the ONLY file you need to edit.
Run the game with:   python play.py

Rules
- The board has `rows` rows and `cols` columns. Row 0 is the top, column 0 is the left.
- The snake starts at (0, 0) with length 1 and score 0.
- move(direction): direction is "U", "D", "L" or "R".
    1. Work out the new head cell.
    2. If it is outside the board, or on a cell the snake already occupies (the tail's cell counts too),
       the game is over: return -1.
    3. Otherwise add the new head. If it is on food, eat it: the score goes up
       by 10 and the snake grows (keep the tail). If not, remove the tail.
    4. Return the score.
- get_body(): return the snake's cells as a list of (row, col), head first.

Hint: a deque is perfect for the body (add the head at the front, remove the
tail from the back), and a set of occupied cells makes "did I hit myself?" fast.
"""
from collections import deque


class SnakeGame:
    def __init__(self, rows, cols, food):
        # food is a list of (row, col) tuples
        # ==========================================
        # TODO: set up the board size, the snake's body, the food and the score
        # ==========================================
        pass

    def move(self, direction):
        # ==========================================
        # TODO: move the snake one cell.
        # Return the score, or -1 if the game is over.
        # ==========================================
        return 0

    def get_body(self):
        # ==========================================
        # TODO: return the snake's cells, head first,
        # e.g. [(0, 2), (0, 1), (0, 0)]
        # ==========================================
        return [(0, 0)]
