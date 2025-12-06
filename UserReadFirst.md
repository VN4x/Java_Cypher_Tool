# CypherTool User Guide

## Overview
CypherTool is a command-line application for encrypting and decrypting messages using various ciphers: ROT13, Atbash, and Custom XOR.

## Running the Application
1. Ensure Java is installed on your system.
2. Compile the application: `javac *.java`
3. Run the application: `java Main`

## Using the Application
The application runs in a loop, allowing multiple operations until you exit.

1. **Select Operation**:
   - Enter `1` to encrypt a message.
   - Enter `2` to decrypt a message.
   - Enter `exit` to quit.

2. **Choose Cipher**:
   - `1` for ROT13 (shifts letters by 13 positions).
   - `2` for Atbash (reverses the alphabet).
   - `3` for Custom XOR (requires a key).

3. **Enter Message**:
   - Type your message when prompted.

4. **Enter Key (for XOR only)**:
   - Provide a string key for encryption/decryption.

## Interpreting Outputs
- The output displays the processed message prefixed with "Encrypted message" or "Decrypted message" followed by the cipher name.
- For XOR encryption, the output is Base64-encoded.
- For decryption, ensure the input is in the correct format (e.g., Base64 for XOR).

Example:
```
Encrypted message (ROT13):
Uryyb
```

Repeat the process for more operations or type `exit` to close the application.