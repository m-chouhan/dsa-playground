# Let's build a Snake game

The board, keyboard input and game loop are written for you. You write the rules of the game.

**You will practise:** queues and deques, hash sets, and checking boundaries.

## Pick a language

Run the commands from inside your language's folder.

| Language | Edit only this file | Test your code | Play |
| --- | --- | --- | --- |
| Python | `python/snake_game.py` | `python3 test.py` | `python3 play.py` |
| Java | `java/SnakeGame.java` | `javac *.java && java Test` | `javac *.java && java Play` |
| C++ | `cpp/snake_game.hpp` | `g++ -std=c++17 test.cpp -o test_snake && ./test_snake` | `g++ -std=c++17 play.cpp -o snake && ./snake` |

On Windows, use `python` instead of `python3`. In PowerShell, run the two halves of `&&` one after the other, and start C++ programs with `.\snake` or `.\test_snake`.

## What you write

A `SnakeGame` class with:

- a constructor `SnakeGame(rows, cols, food)`
- `move(direction)`: direction is `U`, `D`, `L` or `R`. Returns the score, or `-1` if the game is over.
- `get_body()` (Python) / `getBody()` (Java, C++): the snake's cells, head first.

## Rules

1. The snake starts at the top-left cell `(0, 0)` with length 1 and score 0.
2. Each move, work out the new head cell.
3. If the new head is outside the board, or on a cell the snake occupies **before the move**, the game is over: return `-1`. This includes the tail's cell.
4. Otherwise add the new head. If it is on food, eat it: score + 10, and the snake grows (keep the tail). If not, remove the tail.
5. Return the score.

> Solved LeetCode 353? It differs: there, moving into the tail's cell is allowed. Here it is a collision.

## Playing

Type `w` (up), `a` (left), `s` (down) or `d` (right), then press Enter. You can type several at once, like `ddds`. Type `q` to quit. `@` is the head, `o` is the body, `*` is food.

## Think about it

- How long does one `move` take? Can it stay the same however long the snake gets?
- Why might you store the body in two different structures?

Stuck? Open [HINTS.md](HINTS.md) one hint at a time.
