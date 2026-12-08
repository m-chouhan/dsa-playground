import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * Snake: console edition.
 *
 * Compile and run:   javac *.java     then     java Play
 *
 * You do NOT need to edit this file. Write your game logic in SnakeGame.java.
 * This file draws the board, reads your keys and runs the game loop.
 */
public class Play {
    static final int ROWS = 10;               // board height
    static final int COLS = 16;               // board width
    static final int FOOD_COUNT = 8;          // how many food cells to place
    static final boolean CLEAR_SCREEN = true; // set to false if your console shows strange characters
    static final Long SEED = null;            // set to a number to get the same food every game

    /** Play sounds/<name>.wav, or beep if this computer cannot. */
    static void sound(String name) {
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(new File("../sounds/" + name + ".wav"));
             Clip clip = AudioSystem.getClip()) {
            clip.open(audio);
            clip.start();
            Thread.sleep(clip.getMicrosecondLength() / 1000 + 150);
        } catch (Exception e) {
            System.out.print('\007');
            System.out.flush();
        }
    }

    static String line() {
        StringBuilder sb = new StringBuilder("+");
        for (int i = 0; i < 2 * COLS + 1; i++) sb.append('-');
        return sb.append('+').toString();
    }

    static List<int[]> makeFood() {
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                if (r != 0 || c != 0) cells.add(new int[]{r, c});
        Random rng = SEED == null ? new Random() : new Random(SEED);
        Collections.shuffle(cells, rng);
        return new ArrayList<>(cells.subList(0, Math.min(FOOD_COUNT, cells.size())));
    }

    static void draw(List<int[]> body, Set<Integer> food, int score, String message) {
        if (CLEAR_SCREEN) System.out.print("\033[2J\033[H");
        char[][] grid = new char[ROWS][COLS];
        for (char[] row : grid) java.util.Arrays.fill(row, '.');
        for (int code : food) grid[code / COLS][code % COLS] = '*';
        for (int i = 0; i < body.size(); i++) {
            int r = body.get(i)[0], c = body.get(i)[1];
            if (r >= 0 && r < ROWS && c >= 0 && c < COLS) grid[r][c] = i == 0 ? '@' : 'o';
        }
        StringBuilder out = new StringBuilder(line()).append('\n');
        for (char[] row : grid) {
            out.append("| ");
            for (char ch : row) out.append(ch).append(' ');
            out.append("|\n");
        }
        out.append(line()).append('\n');
        out.append("Score: ").append(score).append("   Length: ").append(body.size())
           .append("   Food left: ").append(food.size()).append('\n');
        out.append(message);
        System.out.println(out);
    }

    public static void main(String[] args) throws IOException {
        List<int[]> food = makeFood();
        int[][] foodForGame = new int[food.size()][];
        Set<Integer> remaining = new HashSet<>();
        for (int i = 0; i < food.size(); i++) {
            foodForGame[i] = new int[]{food.get(i)[0], food.get(i)[1]};
            remaining.add(food.get(i)[0] * COLS + food.get(i)[1]);
        }
        SnakeGame game = new SnakeGame(ROWS, COLS, foodForGame);
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int score = 0;
        String message = "Move with w a s d, then press Enter. You can type several at once, like ddds. Type q to quit.";

        boolean started = false;
        while (true) {
            draw(game.getBody(), remaining, score, message);
            if (!started) { sound("start"); started = true; }
            System.out.print("> ");
            System.out.flush();
            String input = in.readLine();
            if (input == null) { System.out.println("\nBye!"); sound("end"); return; }
            message = "";
            for (char ch : input.trim().toLowerCase().toCharArray()) {
                char dir;
                if (ch == 'q') { System.out.println("Bye!"); sound("end"); return; }
                else if (ch == 'w') dir = 'U';
                else if (ch == 'a') dir = 'L';
                else if (ch == 's') dir = 'D';
                else if (ch == 'd') dir = 'R';
                else { message = "Unknown key '" + ch + "'. Use w, a, s or d."; continue; }

                int result = game.move(dir);
                List<int[]> body = game.getBody();
                if (result == -1) {
                    draw(body, remaining, score, "GAME OVER! Final score: " + score);
                    sound("end");
                    return;
                }
                if (result > score) {
                    remaining.remove(body.get(0)[0] * COLS + body.get(0)[1]);
                    score = result;
                }
                if (remaining.isEmpty()) {
                    draw(body, remaining, score, "YOU WIN! You ate all the food. Final score: " + score);
                    sound("end");
                    return;
                }
            }
        }
    }
}
