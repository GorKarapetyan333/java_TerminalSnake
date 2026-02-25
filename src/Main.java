import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static int nx;
    public static int ny;
    public static int applex1 = -1, appley1 = -1;
    public static int snakeIndex = 0;
    public static ArrayList<int[]> snake = new ArrayList<>();

    public static Scanner sc = new Scanner(System.in);

    //for snake wasd errors for the first move
    public static boolean canW = true;
    public static boolean canS = true;
    public static boolean canA = true;
    public static boolean canD = true;

    static void main(String[] args) {
        int[][] matrix = new int[10][30];
        nx = matrix.length / 2;
        ny = matrix[0].length / 2;

        snake.add(snakeIndex, new int[]{nx, ny});

        for (; ; ) {
            if ((-1 == applex1 && -1 == appley1)) {
                appleGenerator();
            }
            if ((nx == applex1 && ny == appley1)) {
                applex1 = -1;
                appley1 = -1;
                snakeIndex++;
                appleGenerator();
            }
            if (snake.size() >= 2 && (nx != applex1 && ny != appley1)) {
                snake.removeLast();
            }

            snakeLegalMove(matrix);
            snakeTeleport(matrix);
            gameMethod(matrix);

            snakeTeleport(matrix);
            snakeLegalMove(matrix);
            moveMethod(matrix);

            snakeTeleport(matrix);
            snakeLegalMove(matrix);
        }
    }

    public static void gameMethod(int[][] matrix) {
        int y = matrix.length - 1; //values given default 10
        int x = matrix[0].length - 1; // values given default 30
        for (int i = 0; i < x; i++) {
            System.out.print("-");
        }
        System.out.println();

        for (int i = 1; i < y; i++) {
            System.out.print("|");
            for (int j = 1; j < x; j++) {
                boolean print = false;
                for (int k = 0; k <= snakeIndex; k++) {
                    if (i == snake.get(k)[0] && j == snake.get(k)[1]) {
                        System.out.print("S");
                        print = true;
                        break;
                    }
                }
                if (!print && i == applex1 && j == appley1) {
                    System.out.print("A");
                    print = true;
                }

                if (!print) {
                    System.out.print(" ");
                }
            }
            System.out.println("|");
        }

        for (int i = 0; i < x; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public static void moveMethod(int[][] matrix) {
        String key = sc.next();
        if (snake.size() == 1) {
            switch (key) {
                case "w" -> snake.addFirst(new int[]{--nx, ny});
                case "a" -> snake.addFirst(new int[]{nx, --ny});
                case "s" -> snake.addFirst(new int[]{++nx, ny});
                case "d" -> snake.addFirst(new int[]{nx, ++ny});
            }
        } else {
            switch (key) {
                case "w" -> {
                    if (canW) {
                        snake.addFirst(new int[]{--nx, ny});
                        canS = false;
                        canD = true;
                        canA = true;
                    }
                }
                case "s" -> {
                    if (canS) {
                        snake.addFirst(new int[]{++nx, ny});
                        canW = false;
                        canD = true;
                        canA = true;
                    }
                }
                case "a" -> {
                    if (canA) {
                        snake.addFirst(new int[]{nx, --ny});
                        canD = false;
                        canW = true;
                        canS = true;
                    }
                }
                case "d" -> {
                    if (canD) {
                        snake.addFirst(new int[]{nx, ++ny});
                        canA = false;
                        canW = true;
                        canS = true;
                    }
                }
            }
        }
    }

    //for the snake to teleport when going into the borders
    public static void snakeTeleport(int[][] matrix) {
        if (nx == matrix.length - 1) {
            nx = 1;
        } else if (nx == 0) {
            nx = matrix.length - 2;
        } else if (ny == matrix[0].length - 1) {
            ny = 1;
        } else if (ny == 0) {
            ny = matrix[0].length - 2;
        }

        snake.set(0, new int[]{nx, ny});
    }

    // for the snake when hitting his body to die
    public static void snakeLegalMove(int[][] matrix) {
        if (snake.size() >= 4) {
            for (int i = 1; i <= snakeIndex + 1; i++) {
                if (snake.get(0)[0] == snake.get(i)[0] && snake.get(0)[1] == snake.get(i)[1]) {
                    System.exit(0);
                }
            }
        }
    }

    // recursive method for generating apple
    public static void appleGenerator() {
        Random rnd = new Random();

        snake.forEach((n) -> {
            if (applex1 == -1 && appley1 == -1) {
                applex1 = rnd.nextInt(8) + 1;
                appley1 = rnd.nextInt(28) + 1;
            }
            if (n[0] == applex1 && n[1] == appley1) {
                applex1 = -1;
                appley1 = -1;
                appleGenerator();
            }
        });
    }
}