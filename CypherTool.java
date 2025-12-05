import java.util.Scanner;
import java.util.function.Function;

public class CypherTool {
    private static final Scanner scanner = new Scanner(System.in);

    // Printable ASCII Range
    // 32 is ' ' (Space)
    // 126 is '~' (Tilde)
    private static final int MIN_CHAR = 32;
    private static final int MAX_CHAR = 126;
    private static final int RANGE = MAX_CHAR - MIN_CHAR + 1; // 95

    public static void main(String[] args) {
        System.out.println("Welcome to the Cypher Tool!");

        while (true) {
            String operationDetails = """
                    Select operation:
                    1. Encrypt
                    2. Decrypt""";
            System.out.println("\n" + operationDetails);

            int operation = getIntInput(1, 2);

            String cypherDetails = """
                    Select cypher:
                    1. ROT13 (Shift 13)
                    2. Atbash (Reverse)
                    3. Caesar (Shift 3)""";
            System.out.println("\n" + cypherDetails);

            int cypher = getIntInput(1, 3);

            System.out.println("\nEnter the message:");
            String message = getValidatedStringInput();

            String result = "";
            String cypherName = "";

            if (operation == 1) { // Encrypt
                switch (cypher) {
                    case 1 -> {
                        result = encryptRot13(message);
                        cypherName = "ROT13";
                    }
                    case 2 -> {
                        result = encryptAtbash(message);
                        cypherName = "Atbash";
                    }
                    case 3 -> {
                        result = encryptCaesar(message);
                        cypherName = "Caesar";
                    }
                }
            } else { // Decrypt
                switch (cypher) {
                    case 1 -> {
                        result = decryptRot13(message);
                        cypherName = "ROT13";
                    }
                    case 2 -> {
                        result = decryptAtbash(message);
                        cypherName = "Atbash";
                    }
                    case 3 -> {
                        result = decryptCaesar(message);
                        cypherName = "Caesar";
                    }
                }
            }

            System.out.println("\n" + (operation == 1 ? "Encrypted" : "Decrypted") + " message (" + cypherName + "):");
            System.out.println(result);

            System.out.println("\nType 'exit' to quit, or press Enter to continue...");
            String exitCheck = scanner.nextLine().trim();
            if (exitCheck.equalsIgnoreCase("exit")) {
                break;
            }
        }
        scanner.close();
    }

    // --- Input Utilities ---

    private static int getIntInput(int min, int max) {
        while (true) {
            System.out.print("$> ");
            String line = scanner.nextLine().trim();

            if (line.equalsIgnoreCase("exit")) {
                System.exit(0);
            }

            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Ignore
            }
            System.out.println("Invalid selection. Please enter a number between " + min + " and " + max + ".");
        }
    }

    private static String getValidatedStringInput() {
        while (true) {
            System.out.print("$> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            return line;
        }
    }

    // --- Encryption/Decryption Algorithms (Full ASCII) ---

    // ROT13: Shift +13
    public static String encryptRot13(String s) {
        return shiftAscii(s, 13);
    }

    public static String decryptRot13(String s) {
        return shiftAscii(s, -13);
    }

    // Atbash: Reverse within the printable range
    public static String encryptAtbash(String s) {
        return applyTransform(s, c -> {
            if (c >= MIN_CHAR && c <= MAX_CHAR) {
                return (char) (MAX_CHAR - (c - MIN_CHAR));
            }
            return c;
        });
    }

    public static String decryptAtbash(String s) {
        return encryptAtbash(s); // Symmetric
    }

    // Caesar: Shift +3
    public static String encryptCaesar(String s) {
        return shiftAscii(s, 3);
    }

    public static String decryptCaesar(String s) {
        return shiftAscii(s, -3);
    }

    /**
     * General Helper for Shifting characters within [MIN_CHAR, MAX_CHAR].
     * Handles positive and negative shifts with wrapping.
     */
    private static String shiftAscii(String s, int shift) {
        return applyTransform(s, c -> {
            if (c >= MIN_CHAR && c <= MAX_CHAR) {
                // Normalize shift to positive modulo range
                int offset = c - MIN_CHAR;
                int newOffset = (offset + shift) % RANGE;
                if (newOffset < 0) {
                    newOffset += RANGE;
                }
                return (char) (MIN_CHAR + newOffset);
            }
            return c;
        });
    }

    private static String applyTransform(String s, Function<Character, Character> transform) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            result.append(transform.apply(c));
        }
        return result.toString();
    }
}
