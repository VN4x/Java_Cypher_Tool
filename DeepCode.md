# Deep Code Explanation

## CypherTool.java

### Overview
CypherTool is a Java console application that provides encryption and decryption services using three different ciphers: ROT13, Atbash, and Custom XOR. It interacts with the user via command-line input to select operations and provide messages.

### Major Parts

#### Main Method
- **Purpose**: Entry point of the application. Initializes a Scanner for user input and enters a loop to continuously process user requests until exit.
- **Implementation**: Uses try-with-resources for Scanner. Prints a greeting and loops calling getInput and processInput.
- **Why**: Simple, imperative loop for interactive CLI app. Try-with-resources ensures Scanner is closed.

#### getInput Method
- **Purpose**: Collects user input for operation (encrypt/decrypt), cipher type, message, and optional key. Validates input and returns an InputData object or null for exit.
- **Implementation**: Nested while loops for input validation. Uses Scanner.nextLine() for input. Checks for "exit" to break.
- **Why**: Robust input handling with validation to prevent invalid operations. Returns structured data via InputData.

#### processInput Method
- **Purpose**: Processes the InputData to perform the encryption/decryption and format the output.
- **Implementation**: Determines encrypt/decrypt, uses switch expression to call appropriate cipher method, formats result with title and cipher name.
- **Why**: Central dispatcher for cipher logic. Switch expression (Java 14+) for concise branching.

#### Cipher Methods
- **ROT13**: Shifts characters by 13 positions in ASCII range 32-126.
- **Atbash**: Reverses characters in ASCII 0-127 by subtracting from 158.
- **XOR**: Applies XOR with key, encodes to Base64 for string output.
- **Implementation**: ROT13 and Atbash use applyTransform with lambdas. XOR uses IntStream for functional byte processing.
- **Why Lambdas**: Concise way to define character transformations without anonymous classes. Functional style fits Java streams.
- **Why Streams**: For XOR, IntStream.range allows functional iteration over indices, applying XOR and putting into ByteBuffer. More readable than loops.

#### applyTransform Method
- **Purpose**: Generic utility to apply a character transformation function to each char in a string.
- **Implementation**: Takes Function<Character, Character>, iterates with for-each, builds StringBuilder.
- **Why**: Reusable for different ciphers, promotes DRY. Uses functional interface for flexibility.

### Collaboration
- Main orchestrates the flow: input -> process -> output.
- getInput creates InputData with user data.
- processInput uses InputData fields to select cipher and operation.
- Cipher methods operate on strings, return results.

## InputData.java

### Overview
A simple data holder class for user input parameters.

### Major Parts
- **Fields**: Public strings for operation, cipher, message, key.
- **Constructor**: Initializes fields, trims message and key.
- **Why**: Simple POJO without encapsulation for ease in this small app. Trimming removes whitespace.

### Collaboration
- Created in CypherTool.getInput, used in processInput to access input values.

## Overall Functionality
The app collaborates by separating concerns: InputData holds data, CypherTool handles logic and UI. Functional programming elements (lambdas, streams) make transformations concise and readable.

## VSCode Debugger Hints Fixed

create a separate file 1vsCd.txt with content:
Convert to try-with-resources
(hints(1): 21:17-21:24) [Ln 21, Col 17]
Convert try-with-resources
(hints(5): 35:29-35:37) [Ln 35, Col 29]
Exporting non-public type through public API
(hints(5): 35:29-35:37) [Ln 35, Col 29]
Exporting non-public type through public API
(hints(6): 84:26-84:38) [Ln 84, Col 26]
The assigned value is never used
(hints(2): 85:25-85:27) [Ln 85, Col 25]
Convert to switch
(hints(7): 89:9-89:11) [Ln 89, Col 9]
Unboxing possibly null value
(hints(3): 139:78-139:79) [Ln 139, Col 78]
Unboxing possibly null value
(hints(4): 143:78-143:79) [Ln 143, Col 78]
thank you