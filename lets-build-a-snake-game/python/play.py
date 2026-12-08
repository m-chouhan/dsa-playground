"""
Snake: console edition.

Run it with:   python play.py

You do NOT need to edit this file. Write your game logic in snake_game.py.
This file draws the board, reads your keys and runs the game loop.
"""
import os
import pathlib
import random
import shutil
import subprocess
import sys

from snake_game import SnakeGame

ROWS = 10              # board height
COLS = 16              # board width
FOOD_COUNT = 8         # how many food cells to place
CLEAR_SCREEN = True    # set to False if your console shows strange characters
SEED = None            # set to a number to get the same food every game

KEYS = {"w": "U", "a": "L", "s": "D", "d": "R"}
LINE = "+" + "-" * (2 * COLS + 1) + "+"

SOUNDS = pathlib.Path(__file__).resolve().parent.parent / "sounds"


def sound(name):
    """Play sounds/<name>.wav, or beep if this computer cannot."""
    path = str(SOUNDS / (name + ".wav"))
    try:
        if sys.platform == "win32":
            import winsound
            winsound.PlaySound(path, winsound.SND_FILENAME)
            return
        names = ["afplay"] if sys.platform == "darwin" else ["paplay", "aplay"]
        player = next(filter(None, map(shutil.which, names)), None)
        if player and "CODESPACES" not in os.environ:
            done = subprocess.run([player, path], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL, timeout=5)
            if done.returncode == 0:
                return
    except Exception:
        pass
    print("\a", end="", flush=True)


def make_food():
    rng = random.Random(SEED)
    cells = [(r, c) for r in range(ROWS) for c in range(COLS) if (r, c) != (0, 0)]
    return rng.sample(cells, min(FOOD_COUNT, len(cells)))


def draw(body, food, score, message):
    if CLEAR_SCREEN:
        print("\033[2J\033[H", end="")
    grid = [["." for _ in range(COLS)] for _ in range(ROWS)]
    for r, c in food:
        grid[r][c] = "*"
    for i, (r, c) in enumerate(body):
        if 0 <= r < ROWS and 0 <= c < COLS:
            grid[r][c] = "@" if i == 0 else "o"
    print(LINE)
    for row in grid:
        print("| " + " ".join(row) + " |")
    print(LINE)
    print(f"Score: {score}   Length: {len(body)}   Food left: {len(food)}")
    print(message)


def main():
    food = make_food()
    game = SnakeGame(ROWS, COLS, list(food))
    remaining = set(food)
    score = 0
    message = "Move with w a s d, then press Enter. You can type several at once, like ddds. Type q to quit."

    started = False
    while True:
        body = [tuple(cell) for cell in game.get_body()]
        draw(body, remaining, score, message)
        if not started:
            sound("start")
            started = True
        try:
            line = input("> ")
        except EOFError:
            print("\nBye!")
            sound("end")
            return
        message = ""
        for ch in line.strip().lower():
            if ch == "q":
                print("Bye!")
                sound("end")
                return
            if ch not in KEYS:
                message = f"Unknown key '{ch}'. Use w, a, s or d."
                continue
            result = game.move(KEYS[ch])
            body = [tuple(cell) for cell in game.get_body()]
            if result == -1:
                draw(body, remaining, score, f"GAME OVER! Final score: {score}")
                sound("end")
                return
            if result > score:
                remaining.discard(body[0])
                score = result
            if not remaining:
                draw(body, remaining, score, f"YOU WIN! You ate all the food. Final score: {score}")
                sound("end")
                return


if __name__ == "__main__":
    main()
