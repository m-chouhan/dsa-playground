// Snake: console edition.
//
// Compile and run:   g++ -std=c++17 play.cpp -o snake     then     ./snake
//
// You do NOT need to edit this file. Write your game logic in snake_game.hpp.
// This file draws the board, reads your keys and runs the game loop.
#include <algorithm>
#include <cctype>
#include <cstdlib>
#include <iostream>
#include <random>
#include <set>
#include <string>
#include <utility>
#include <vector>

#include "snake_game.hpp"

using namespace std;

const int ROWS = 10;              // board height
const int COLS = 16;              // board width
const int FOOD_COUNT = 8;         // how many food cells to place
const bool CLEAR_SCREEN = true;   // set to false if your console shows strange characters
const int SEED = -1;              // set to a number >= 0 to get the same food every game

// Play ../sounds/<name>.wav, or beep if this computer cannot.
void sound(const string& name) {
    string path = "../sounds/" + name + ".wav";
#if defined(_WIN32)
    string command = "powershell -NoProfile -c \"(New-Object Media.SoundPlayer '" + path + "').PlaySync()\" >nul 2>&1";
#elif defined(__APPLE__)
    string command = "afplay " + path + " >/dev/null 2>&1";
#else
    string command = "test -z \"$CODESPACES\" && (paplay " + path + " || aplay " + path + ") >/dev/null 2>&1";
#endif
    if (system(command.c_str()) != 0) cout << '\a' << flush;
}

string line() { return "+" + string(2 * COLS + 1, '-') + "+"; }

vector<pair<int, int>> makeFood() {
    vector<pair<int, int>> cells;
    for (int r = 0; r < ROWS; r++)
        for (int c = 0; c < COLS; c++)
            if (r != 0 || c != 0) cells.push_back({r, c});
    mt19937 rng(SEED >= 0 ? (unsigned)SEED : random_device{}());
    shuffle(cells.begin(), cells.end(), rng);
    cells.resize(min((int)cells.size(), FOOD_COUNT));
    return cells;
}

void draw(const vector<pair<int, int>>& body, const set<pair<int, int>>& food, int score, const string& message) {
    if (CLEAR_SCREEN) cout << "\033[2J\033[H";
    vector<string> grid(ROWS, string(COLS, '.'));
    for (auto [r, c] : food) grid[r][c] = '*';
    for (size_t i = 0; i < body.size(); i++) {
        auto [r, c] = body[i];
        if (r >= 0 && r < ROWS && c >= 0 && c < COLS) grid[r][c] = i == 0 ? '@' : 'o';
    }
    cout << line() << "\n";
    for (const string& row : grid) {
        cout << "| ";
        for (char ch : row) cout << ch << ' ';
        cout << "|\n";
    }
    cout << line() << "\n";
    cout << "Score: " << score << "   Length: " << body.size() << "   Food left: " << food.size() << "\n";
    cout << message << endl;
}

int main() {
    vector<pair<int, int>> food = makeFood();
    SnakeGame game(ROWS, COLS, food);
    set<pair<int, int>> remaining(food.begin(), food.end());
    int score = 0;
    string message = "Move with w a s d, then press Enter. You can type several at once, like ddds. Type q to quit.";

    bool started = false;
    while (true) {
        draw(game.getBody(), remaining, score, message);
        if (!started) { sound("start"); started = true; }
        cout << "> " << flush;
        string input;
        if (!getline(cin, input)) { cout << "\nBye!" << endl; sound("end"); return 0; }
        message = "";
        for (char raw : input) {
            char ch = (char)tolower((unsigned char)raw);
            if (isspace((unsigned char)ch)) continue;
            char dir;
            if (ch == 'q') { cout << "Bye!" << endl; sound("end"); return 0; }
            else if (ch == 'w') dir = 'U';
            else if (ch == 'a') dir = 'L';
            else if (ch == 's') dir = 'D';
            else if (ch == 'd') dir = 'R';
            else { message = string("Unknown key '") + ch + "'. Use w, a, s or d."; continue; }

            int result = game.move(dir);
            vector<pair<int, int>> body = game.getBody();
            if (result == -1) {
                draw(body, remaining, score, "GAME OVER! Final score: " + to_string(score));
                sound("end");
                return 0;
            }
            if (result > score) {
                remaining.erase(body[0]);
                score = result;
            }
            if (remaining.empty()) {
                draw(body, remaining, score, "YOU WIN! You ate all the food. Final score: " + to_string(score));
                sound("end");
                return 0;
            }
        }
    }
}
