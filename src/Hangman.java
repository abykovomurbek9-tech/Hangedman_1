import java.util.Scanner;
import java.util.Random;

public class Hangman {

    // Colors for console
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String CYAN = "\u001B[36m";

    // Общие переменные (их используют сразу несколько методов)
    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    static String[] shortWords = {"cat", "dog", "fox", "bear", "wolf", "horse", "tiger", "java", "code", "pizza"};
    static String[] longWords = {"giraffe", "penguin", "dolphin", "elephant", "compiler", "keyboard", "chocolate", "germany"};

    static int score = 0;
    static int mode;
    static int lives;
    static int hints;
    static int mult;
    static int len;
    static String word;
    static char[] shown;
    static String used;
    static int mistakes;
    static boolean win;

    // 1. Главный метод
    public static void main(String[] args) {
        int again = 1;

        while (again == 1) {

            chooseMode();
            chooseWord();

            // ----- Prepare game -----
            shown = new char[word.length()];
            for (int i = 0; i < shown.length; i++) {
                shown[i] = '_';
            }
            used = "";
            mistakes = 0;
            win = false;

            // ----- Game -----
            while (mistakes < lives && win == false) {

                showScreen();

                String input = sc.next().toLowerCase();

                if (input.equals("!")) {
                    useHint();
                } else if (input.length() == 1) {
                    guessLetter(input);
                } else {
                    guessWord(input);
                }

                checkWin();
            }

            endGame();

            System.out.println("\nPlay again? 1 - Yes, 2 - Exit");
            again = sc.nextInt();
        }

        System.out.println(CYAN + "Bye!" + RESET);
    }

    // 2. Выбор режима
    static void chooseMode() {
        System.out.println(CYAN + "\nChoose mode:" + RESET);
        System.out.println("1 - Easy (6 lives)");
        System.out.println("2 - Medium (4 lives)");
        System.out.println("3 - Hard (3 lives)");
        mode = sc.nextInt();
        while (mode < 1 || mode > 3) {
            System.out.println(RED + "Enter 1, 2 or 3" + RESET);
            mode = sc.nextInt();
        }

        if (mode == 1) {
            lives = 6;
            hints = 2;
            mult = 1;
        } else if (mode == 2) {
            lives = 4;
            hints = 1;
            mult = 2;
        } else {
            lives = 3;
            hints = 0;
            mult = 3;
        }
    }

    // 3. Выбор длины слова и самого слова
    static void chooseWord() {
        System.out.println(CYAN + "\nChoose words:" + RESET);
        System.out.println("1 - Short (3-5 letters)");
        System.out.println("2 - Long (6+ letters)");
        len = sc.nextInt();
        while (len != 1 && len != 2) {
            System.out.println(RED + "Enter 1 or 2" + RESET);
            len = sc.nextInt();
        }

        if (len == 1) {
            word = shortWords[rnd.nextInt(shortWords.length)];
        } else {
            word = longWords[rnd.nextInt(longWords.length)];
        }
    }

    // 4. Показ игрового экрана
    static void showScreen() {
        System.out.println(CYAN + "\n--------------------------------" + RESET);
        drawGallows(mode, mistakes, lives);

        System.out.print(YELLOW + "Word: ");
        for (int i = 0; i < shown.length; i++) {
            System.out.print(shown[i] + " ");
        }
        System.out.println(RESET);
        System.out.println("Used letters: " + used);

        if (lives - mistakes == 1) {
            System.out.println("Lives: " + RED + (lives - mistakes) + RESET + "  Hints: " + hints);
        } else {
            System.out.println("Lives: " + GREEN + (lives - mistakes) + RESET + "  Hints: " + hints);
        }
        System.out.println("Enter a letter, a word, or ! for a hint:");
    }

    // 5. Подсказка
    static void useHint() {
        if (hints > 0 && mistakes < lives - 1) {
            char hintLetter = ' ';
            for (int i = 0; i < word.length(); i++) {
                if (shown[i] == '_' && hintLetter == ' ') {
                    hintLetter = word.charAt(i);
                }
            }
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == hintLetter) {
                    shown[i] = hintLetter;
                }
            }
            used = used + hintLetter + " ";
            hints = hints - 1;
            mistakes = mistakes + 1;
            System.out.println(YELLOW + "Hint used! But you lose one life." + RESET);
        } else {
            System.out.println(RED + "No hints available." + RESET);
        }
    }

    // 6. Ввод одной буквы
    static void guessLetter(String input) {
        if (used.contains(input)) {
            System.out.println(YELLOW + "You already used this letter!" + RESET);
        } else {
            used = used + input + " ";
            if (word.contains(input)) {
                char letter = input.charAt(0);
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == letter) {
                        shown[i] = letter;
                    }
                }
                System.out.println(GREEN + "Correct letter!" + RESET);
            } else {
                mistakes = mistakes + 1;
                System.out.println(RED + "No such letter." + RESET);
            }
        }
    }

    // 7. Ввод слова целиком
    static void guessWord(String input) {
        if (input.equals(word)) {
            for (int i = 0; i < word.length(); i++) {
                shown[i] = word.charAt(i);
            }
        } else {
            mistakes = mistakes + 1;
            System.out.println(RED + "Wrong word!" + RESET);
        }
    }

    // 8. Проверка победы
    static void checkWin() {
        win = true;
        for (int i = 0; i < shown.length; i++) {
            if (shown[i] == '_') {
                win = false;
            }
        }
    }

    // 9. Конец игры
    static void endGame() {
        System.out.println(CYAN + "\n================================" + RESET);
        drawGallows(mode, mistakes, lives);

        if (win) {
            int points = (lives - mistakes) * 10 * mult;
            score = score + points;
            System.out.println(GREEN + "YOU WIN! Word: " + word + "  +" + points + " points" + RESET);
        } else {
            System.out.println(RED + "YOU LOST. The word was: " + word + RESET);
        }
        System.out.println(CYAN + "Total score: " + score + RESET);
    }

    // 10. Рисует виселицу знаками ?
    static void drawGallows(int mode, int m, int lives) {
        boolean head = false;
        boolean body = false;
        boolean leftArm = false;
        boolean rightArm = false;
        boolean leftLeg = false;
        boolean rightLeg = false;

        if (mode == 1) {
            // Easy: head, body, arm, arm, leg, leg
            head = m >= 1;
            body = m >= 2;
            leftArm = m >= 3;
            rightArm = m >= 4;
            leftLeg = m >= 5;
            rightLeg = m >= 6;
        } else if (mode == 2) {
            // Medium: head, body, both arms, both legs
            head = m >= 1;
            body = m >= 2;
            leftArm = m >= 3;
            rightArm = m >= 3;
            leftLeg = m >= 4;
            rightLeg = m >= 4;
        } else {
            // Hard: head, body with arms, both legs
            head = m >= 1;
            body = m >= 2;
            leftArm = m >= 2;
            rightArm = m >= 2;
            leftLeg = m >= 3;
            rightLeg = m >= 3;
        }

        // Face depends on lives left
        String face = "[o_o]";
        if (m >= lives) {
            face = "[x_x]";
        } else if (lives - m == 1) {
            face = "[T_T]";
        }

        // Head
        String headLine = "";
        if (head) {
            headLine = "     " + face;
        }

        // Body (3 signs wide)
        String bodyPart = "   ";
        if (body) {
            bodyPart = "???";
        }

        // Top row: shoulders and arms
        String leftTop = "  ";
        String rightTop = "  ";
        if (leftArm) {
            leftTop = "??";
        }
        if (rightArm) {
            rightTop = "??";
        }
        String row1 = "    " + leftTop + bodyPart + rightTop;

        // Bottom row: arms down
        String leftLow = " ";
        String rightLow = " ";
        if (leftArm) {
            leftLow = "?";
        }
        if (rightArm) {
            rightLow = "?";
        }
        String row2 = "    " + leftLow + " " + bodyPart + " " + rightLow;

        // Legs right under the body
        String ll = " ";
        String rl = " ";
        if (leftLeg) {
            ll = "?";
        }
        if (rightLeg) {
            rl = "?";
        }
        String legs = "    " + "  " + ll + " " + rl;

        System.out.println(YELLOW + "    ???????????");
        System.out.println("    ??       |");
        System.out.println("    ??" + RED + headLine + YELLOW);
        System.out.println("    ??" + RED + row1 + YELLOW);
        System.out.println("    ??" + RED + row2 + YELLOW);
        System.out.println("    ??" + RED + legs + YELLOW);
        System.out.println("    ??" + RED + legs + YELLOW);
        System.out.println("?????????????????" + RESET);
    }
}