import java.util.*;

class InputData {
    public String operation;
    public String cipher;
    public String message;
    public String key;

    public InputData(String operation, String cipher, String message, String key) {
        this.operation = operation;
        this.cipher = cipher;
        this.message = message.trim();
        this.key = key.trim();
    }
}

public class CypherTool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Cypher Tool!");

        while (true) {
            InputData input = getInput(scanner);
            if (input == null) {
                break;
            }
            String result = processInput(input);
            System.out.println(result);
        }
        scanner.close();
    }

    public static InputData getInput(Scanner scanner) {
        while (true) {
            System.out.println("\nSelect operation:");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.print("$> ");
            String opInput = scanner.nextLine().trim();
            if (opInput.equalsIgnoreCase("exit")) {
                return null;
            }
            if (!opInput.equals("1") && !opInput.equals("2")) {
                System.out.println("Invalid operation. Please choose 1 or 2, or 'exit'.");
                continue;
            }

            System.out.println("\nSelect cypher:");
            System.out.println("1. ROT13");
            System.out.println("2. Atbash");
            System.out.println("3. Custom XOR");
            System.out.print("$> ");
            String cipherInput = scanner.nextLine().trim();
            if (!cipherInput.equals("1") && !cipherInput.equals("2") && !cipherInput.equals("3")) {
                System.out.println("Invalid cypher. Please choose 1, 2, or 3.");
                continue;
            }

            System.out.println("\nEnter the message:");
            System.out.print("$> ");
            String message = scanner.nextLine().trim();
            if (message.isEmpty()) {
                System.out.println("Message cannot be empty. Please try again.");
                continue;
            }

            String key = "";
            if (cipherInput.equals("3")) {
                System.out.println("\nEnter key for XOR (string):");
                System.out.print("$> ");
                key = scanner.nextLine().trim();
                if (key.isEmpty()) {
                    System.out.println("Key cannot be empty. Please try again.");
                    continue;
                }
            }

            return new InputData(opInput.equals("1") ? "encrypt" : "decrypt", cipherInput, message, key);
        }
    }

    public static String processInput(InputData input) {
        String result = "";
        boolean isEncrypt = "encrypt".equals(input.operation);
        String title = (isEncrypt ? "Encrypted" : "Decrypted") + " message";

        if (input.cipher.equals("1")) {
            result = isEncrypt ? encryptRot13(input.message) : decryptRot13(input.message);
        } else if (input.cipher.equals("2")) {
            result = isEncrypt ? encryptAtbash(input.message) : decryptAtbash(input.message);
        } else {
            result = isEncrypt ? encryptXor(input.message, input.key) : decryptXor(input.message, input.key);
        }

        return title + " (" + getCipherName(input.cipher) + "):\n" + result;
    }

    private static String getCipherName(String cipher) {
        return cipher.equals("1") ? "ROT13" : cipher.equals("2") ? "Atbash" : "Custom XOR";
    }

    public static String encryptRot13(String s) {
        return transformRot13(s, true);
    }

    public static String decryptRot13(String s) {
        return transformRot13(s, false);
    }

    private static String transformRot13(String s, boolean encrypt) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c >= 0 && c <= 127) {
                int offset = encrypt ? 13 : -13;
                int moved = (c - 32 + offset) % 95;
                if (moved < 0)
                    moved += 95;
                sb.append((char) (moved + 32));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String encryptAtbash(String s) {
        return transformAtbash(s, true);
    }

    public static String decryptAtbash(String s) {
        return transformAtbash(s, false);
    }

    private static String transformAtbash(String s, boolean encrypt) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c >= 0 && c <= 127) {
                sb.append((char) (158 - c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String encryptXor(String s, String key) {
        byte[] inputBytes = s.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        byte[] keyBytes = key.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        byte[] output = new byte[inputBytes.length];
        for (int i = 0; i < inputBytes.length; i++) {
            output[i] = (byte) (inputBytes[i] ^ keyBytes[i % keyBytes.length]);
        }
        return java.util.Base64.getEncoder().encodeToString(output);
    }

    public static String decryptXor(String encoded, String key) {
        try {
            byte[] inputBytes = java.util.Base64.getDecoder().decode(encoded);
            byte[] keyBytes = key.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
            byte[] output = new byte[inputBytes.length];
            for (int i = 0; i < inputBytes.length; i++) {
                output[i] = (byte) (inputBytes[i] ^ keyBytes[i % keyBytes.length]);
            }
            return new String(output, java.nio.charset.StandardCharsets.US_ASCII);
        } catch (Exception e) {
            return "Invalid Base64 input.";
        }
    }
}
