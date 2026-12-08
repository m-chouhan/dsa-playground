"""Checks your snake_game.py. Run it with:   python3 test.py   (no need to edit this file)"""
import pathlib
import sys

from snake_game import SnakeGame

CASES = pathlib.Path(__file__).resolve().parent.parent / "tests" / "cases.txt"


def cell(text):
    return tuple(int(x) for x in text.split(","))


def load():
    cases = []
    for line in CASES.read_text().splitlines():
        words = line.split()
        if not words or words[0].startswith("#"):
            continue
        if words[0] == "case":
            cases.append({"name": line[5:], "food": [], "moves": []})
        elif words[0] == "board":
            cases[-1]["size"] = (int(words[1]), int(words[2]))
        elif words[0] == "food":
            cases[-1]["food"] = [cell(w) for w in words[1:]]
        else:
            cases[-1]["moves"].append((words[1], int(words[2]), [cell(w) for w in words[3:]]))
    return cases


def run(case):
    """Return None if the case passes, otherwise a description of the first problem."""
    game = SnakeGame(*case["size"], list(case["food"]))
    body = [tuple(c) for c in game.get_body()]
    if body != [(0, 0)]:
        return f"at the start, expected body [(0, 0)], got {body}"
    for number, (direction, expected, expected_body) in enumerate(case["moves"], 1):
        result = game.move(direction)
        if result != expected:
            return f"move {number} ({direction}): expected result {expected}, got {result}"
        if expected != -1:
            body = [tuple(c) for c in game.get_body()]
            if body != expected_body:
                return f"move {number} ({direction}): expected body {expected_body}, got {body}"
    return None


def main():
    cases = load()
    passed = 0
    for case in cases:
        try:
            problem = run(case)
        except Exception as error:
            problem = f"your code raised {type(error).__name__}: {error}"
        if problem is None:
            passed += 1
            print("PASS ", case["name"])
        else:
            print("FAIL ", case["name"])
            print("      " + problem)
    print(f"\n{passed}/{len(cases)} passed")
    sys.exit(0 if passed == len(cases) else 1)


if __name__ == "__main__":
    main()
