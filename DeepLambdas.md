# DeepLambdas.md

## Introduction

In the refactored CypherTool code, lambdas are extensively used to implement encryption and decryption algorithms in a modular and readable way.

## How Lambdas are Used

Lambdas are used in two main contexts:

1. **Character Transformation**: Using the `applyTransform` method, which takes a `Function<Character, Character>` to transform each character in the input string.

2. **Stream Operations**: In XOR encryption/decryption, using `IntStream.range().forEach()` with lambdas to process byte arrays.

## Why Lambdas Over Traditional Methods

Traditional methods would require duplicating loop logic for each cipher. For example, each encrypt/decrypt method would have its own for loop iterating over characters, leading to code duplication.

Lambdas allow passing the specific transformation logic as a parameter, keeping the iteration logic in one place.

## Benefits

- **Readability**: The transformation logic is concise and directly visible in the method call.

- **Modularity**: Separation of iteration (in applyTransform) from business logic (the lambda).

- **Maintainability**: Changes to iteration logic only need to be made in one place.

## Examples

### Example 1: ROT13 Encryption

```java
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
```

Here, the lambda `c -> { ... }` defines how to transform each character for ROT13.

### Example 2: XOR Encryption

```java
IntStream.range(0, inputBytes.length).forEach(i -> bb.put((byte)(inputBytes[i] ^ keyBytes[i % keyBytes.length])));
```

The lambda `i -> bb.put(...)` processes each index in the stream.

## Conclusion

Lambdas enable functional programming style in Java, making the code more expressive and less prone to errors from duplicated logic.