// Checks your snake_game.hpp. No need to edit this file.
// Run:   g++ -std=c++17 test.cpp -o test_snake     then     ./test_snake
#include <fstream>
#include <iostream>
#include <sstream>
#include <string>
#include <utility>
#include <vector>

#include "snake_game.hpp"

using namespace std;

struct Move { char dir; int expected; string body; };
struct Case { string name; int rows = 0, cols = 0; vector<pair<int, int>> food; vector<Move> moves; };

string text(const vector<pair<int, int>>& cells) {
    string out;
    for (auto [r, c] : cells) out += (out.empty() ? "" : " ") + to_string(r) + "," + to_string(c);
    return out;
}

// Returns "" if the case passes, otherwise a description of the first problem.
string run(const Case& t) {
    SnakeGame game(t.rows, t.cols, t.food);
    string got = text(game.getBody());
    if (got != "0,0") return "at the start, expected body [0,0], got [" + got + "]";
    for (size_t i = 0; i < t.moves.size(); i++) {
        const Move& m = t.moves[i];
        string where = "move " + to_string(i + 1) + " (" + m.dir + "): ";
        int result = game.move(m.dir);
        if (result != m.expected)
            return where + "expected result " + to_string(m.expected) + ", got " + to_string(result);
        if (m.expected != -1) {
            got = text(game.getBody());
            if (got != m.body) return where + "expected body [" + m.body + "], got [" + got + "]";
        }
    }
    return "";
}

int main() {
    ifstream file("../tests/cases.txt");
    if (!file) { cout << "Run this from inside the cpp folder." << endl; return 1; }
    vector<Case> cases;
    string line;
    while (getline(file, line)) {
        istringstream in(line);
        string kind, word;
        if (!(in >> kind) || kind[0] == '#') continue;
        if (kind == "case") { cases.push_back({}); cases.back().name = line.substr(5); }
        else if (kind == "board") in >> cases.back().rows >> cases.back().cols;
        else if (kind == "food") {
            while (in >> word) {
                size_t comma = word.find(',');
                cases.back().food.push_back({stoi(word.substr(0, comma)), stoi(word.substr(comma + 1))});
            }
        } else {
            Move m{};
            in >> m.dir >> m.expected;
            while (in >> word) m.body += (m.body.empty() ? "" : " ") + word;
            cases.back().moves.push_back(m);
        }
    }
    size_t passed = 0;
    for (const Case& t : cases) {
        // Printed first, so a crash still shows which case caused it.
        cout << "....  " << t.name << flush;
        string problem = run(t);
        if (problem.empty()) { passed++; cout << "\rPASS  " << t.name << endl; }
        else cout << "\rFAIL  " << t.name << "\n      " << problem << endl;
    }
    cout << "\n" << passed << "/" << cases.size() << " passed" << endl;
    return passed == cases.size() ? 0 : 1;
}
