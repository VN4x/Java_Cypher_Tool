public class InputData {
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