import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Checks your SnakeGame.java. Run: javac *.java then java Test (no need to edit this file). */
public class Test {
    static String body(List<int[]> cells) {
        StringBuilder sb = new StringBuilder();
        for (int[] c : cells) sb.append(sb.length() == 0 ? "" : " ").append(c[0]).append(',').append(c[1]);
        return sb.toString();
    }

    /** Returns null if the case passes, otherwise a description of the first problem. */
    static String run(int rows, int cols, int[][] food, List<String[]> moves) {
        SnakeGame game = new SnakeGame(rows, cols, food);
        String got = body(game.getBody());
        if (!got.equals("0,0")) return "at the start, expected body [0,0], got [" + got + "]";
        for (int i = 0; i < moves.size(); i++) {
            String[] m = moves.get(i);
            String where = "move " + (i + 1) + " (" + m[1] + "): ";
            int expected = Integer.parseInt(m[2]);
            int result = game.move(m[1].charAt(0));
            if (result != expected) return where + "expected result " + expected + ", got " + result;
            if (expected != -1) {
                String want = String.join(" ", java.util.Arrays.copyOfRange(m, 3, m.length));
                got = body(game.getBody());
                if (!got.equals(want)) return where + "expected body [" + want + "], got [" + got + "]";
            }
        }
        return null;
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(Path.of("..", "tests", "cases.txt")));
        lines.add("case end");
        String name = null;
        int rows = 0, cols = 0, total = 0, passed = 0;
        int[][] food = new int[0][];
        List<String[]> moves = new ArrayList<>();
        for (String line : lines) {
            String[] w = line.trim().split("\\s+");
            if (w[0].equals("case")) {
                if (name != null) {
                    total++;
                    String problem;
                    try {
                        problem = run(rows, cols, food, moves);
                    } catch (Exception e) {
                        problem = "your code threw " + e;
                    }
                    if (problem == null) { passed++; System.out.println("PASS  " + name); }
                    else System.out.println("FAIL  " + name + "\n      " + problem);
                }
                name = line.substring(5);
                food = new int[0][];
                moves = new ArrayList<>();
            } else if (w[0].equals("board")) {
                rows = Integer.parseInt(w[1]);
                cols = Integer.parseInt(w[2]);
            } else if (w[0].equals("food")) {
                food = new int[w.length - 1][];
                for (int i = 1; i < w.length; i++) {
                    String[] rc = w[i].split(",");
                    food[i - 1] = new int[]{Integer.parseInt(rc[0]), Integer.parseInt(rc[1])};
                }
            } else if (w[0].equals("move")) {
                moves.add(w);
            }
        }
        System.out.println("\n" + passed + "/" + total + " passed");
        System.exit(passed == total ? 0 : 1);
    }
}
