import java.util.*;
import java.util.stream.IntStream;
import java.nio.ByteBuffer;

public class CypherTool {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\nHei, krüpteerime!");

            while (true) {
                InputData input = getInput(scanner);
                if (input == null) {
                    break;
                }
                String result = processInput(input);
                System.out.println(result);
            }
        }
    }

    public static InputData getInput(Scanner scanner) {
        while (true) {
            System.out.println("\nTee valik:");
            System.out.println("1. KRÜPTEERI");
            System.out.println("2. deKrüpteeri");
            System.out.print("$> ");
            String opInput = scanner.nextLine().trim();
            if (opInput.equalsIgnoreCase("exit")) {
                return null;
            }
            if (!opInput.equals("1") && !opInput.equals("2")) {
                System.out.println("Vale vastus, valida on 1 2 'exit'.");
                continue;
            }

            System.out.println("\nAlgoritmi valik:");
            System.out.println("1. ROT13");
            System.out.println("2. Atbash");
            System.out.println("3. Custom XOR");
            System.out.print("$> ");
            String cipherInput = scanner.nextLine().trim();
            if (!cipherInput.equals("1") && !cipherInput.equals("2") && !cipherInput.equals("3")) {
                System.out.println("Vale vastus, valida on 1  2  3.");
                continue;
            }

            System.out.println("\nEnter the message:");
            System.out.print("$> ");
            String message = scanner.nextLine().trim();
            if (message.isEmpty()) {
                System.out.println("pane ikka number ka.");
                continue;
            }

            String key = "";
            if (cipherInput.equals("3")) {
                System.out.println("\nkood XOR jaoks (string):");
                System.out.print("$> ");
                key = scanner.nextLine().trim();
                if (key.isEmpty()) {
                    System.out.println("proovi uuesti.");
                    continue;
                }
            }

            return new InputData(opInput.equals("1") ? "encrypt" : "decrypt", cipherInput, message, key);
        }
    }

    public static String processInput(InputData input) {
        String result;
        boolean isEncrypt = "encrypt".equals(input.operation);
        String title = (isEncrypt ? "Encrypted" : "Decrypted") + " message";

        switch (input.cipher) {
            case "1" -> result = isEncrypt ? encryptRot13(input.message) : decryptRot13(input.message);
            case "2" -> result = isEncrypt ? encryptAtbash(input.message) : decryptAtbash(input.message);
            default -> result = isEncrypt ? encryptXor(input.message, input.key) : decryptXor(input.message, input.key);
        }

        return title + " (" + getCipherName(input.cipher) + "):\n" + result;
    }

    private static String getCipherName(String cipher) {
        return cipher.equals("1") ? "ROT13" : cipher.equals("2") ? "Atbash" : "Custom XOR";
    }

    private static String applyTransform(String input, java.util.function.Function<Character, Character> transform) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            sb.append(transform.apply(c));
        }
        return sb.toString();
    }

    public static String encryptRot13(String s) {
        return applyTransform(s, c -> {
            if (c >= 0 && c <= 127) {
                int offset = 13;
                int moved = (c - 32 + offset) % 95;
                if (moved < 0) moved += 95;
                return (char) (moved + 32);
            } else {
                return c;
            }
        });
    }

    public static String decryptRot13(String s) {
        return applyTransform(s, c -> {
            if (c >= 0 && c <= 127) {
                int offset = -13;
                int moved = (c - 32 + offset) % 95;
                if (moved < 0) moved += 95;
                return (char) (moved + 32);
            } else {
                return c;
            }
        });
    }

    public static String encryptAtbash(String s) {
        return applyTransform(s, c -> {
            if (c == null) return null;
            char ch = c;
            return ch >= 0 && ch <= 127 ? (char)(158 - ch) : ch;
        });
    }

    public static String decryptAtbash(String s) {
        return applyTransform(s, c -> {
            if (c == null) return null;
            char ch = c;
            return ch >= 0 && ch <= 127 ? (char)(158 - ch) : ch;
        });
    }

    public static String encryptXor(String s, String key) {
        byte[] inputBytes = s.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        byte[] keyBytes = key.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        ByteBuffer bb = ByteBuffer.allocate(inputBytes.length);
                IntStream.range(0, inputBytes.length).forEach(i -> bb.put((byte)(inputBytes[i] ^ keyBytes[i % keyBytes.length])));
        return java.util.Base64.getEncoder().encodeToString(bb.array());
    }

    public static String decryptXor(String encoded, String key) {
        try {
            byte[] inputBytes = java.util.Base64.getDecoder().decode(encoded);
            byte[] keyBytes = key.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
            ByteBuffer bb = ByteBuffer.allocate(inputBytes.length);
            IntStream.range(0, inputBytes.length).forEach(i -> bb.put((byte)(inputBytes[i] ^ keyBytes[i % keyBytes.length])));
            return new String(bb.array(), java.nio.charset.StandardCharsets.US_ASCII);
        } catch (Exception e) {
            return "Invalid Base64 input.";
        }
    }
}
