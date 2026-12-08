// Snake game logic. This is the ONLY file you need to edit.
// Compile and run:   g++ -std=c++17 play.cpp -o snake     then     ./snake
//
// Rules
// - The board has `rows` rows and `cols` columns. Row 0 is the top, column 0 is the left.
// - The snake starts at (0, 0) with length 1 and score 0.
// - move(direction): direction is 'U', 'D', 'L' or 'R'.
//     1. Work out the new head cell.
//     2. If it is outside the board, or on a cell the snake already occupies (the tail's cell counts too),
//        the game is over: return -1.
//     3. Otherwise add the new head. If it is on food, eat it: the score goes up
//        by 10 and the snake grows (keep the tail). If not, remove the tail.
//     4. Return the score.
// - getBody(): return the snake's cells as {row, col} pairs, head first.
//
// Hint: a deque is perfect for the body (push_front the head, pop_back the tail),
// and a set of occupied cells makes "did I hit myself?" fast.
#pragma once

#include <deque>
#include <set>
#include <utility>
#include <vector>

using namespace std;

class SnakeGame {
    // ==========================================
    // TODO: add your member variables here (board size, body, occupied cells, food, score)
    // ==========================================

public:
    SnakeGame(int rows, int cols, const vector<pair<int, int>>& food) {
        // food[i] is {row, col}
        // ==========================================
        // TODO: set up the board size, the snake's body, the food and the score
        // ==========================================
        (void)rows; (void)cols; (void)food;   // remove this line once you use them
    }

    int move(char direction) {
        // ==========================================
        // TODO: move the snake one cell.
        // Return the score, or -1 if the game is over.
        // ==========================================
        (void)direction;   // remove this line once you use it
        return 0;
    }

    vector<pair<int, int>> getBody() {
        // ==========================================
        // TODO: return the snake's cells, head first
        // ==========================================
        return {{0, 0}};
    }
};
