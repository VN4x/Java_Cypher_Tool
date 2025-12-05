# Understanding Lambdas in This Project

## 1. What is a Lambda?
In Java, a **Lambda Expression** is a short block of code which takes in parameters and returns a value. It's essentially a method without a name that can be passed around as if it were a variable.

Think of it as: **"Treating code as data."**

## 2. Where are they in our code?
You can find lambdas in `CypherTool.java` inside the encryption methods. Look for the arrow syntax `->`.

### Example 1: Inside `shiftAscii`
```java
private static String shiftAscii(String s, int shift) {
    //   v--- THIS IS THE LAMBDA ---v
    return applyTransform(s, c -> {
        if (c >= MIN_CHAR && c <= MAX_CHAR) {
            // ... math logic ...
            return (char) (MIN_CHAR + newOffset);
        }
        return c;
    });
}
```

### Example 2: Inside `encryptAtbash`
```java
public static String encryptAtbash(String s) {
    //   v--- THIS IS THE LAMBDA ---v
    return applyTransform(s, c -> {
        if (c >= MIN_CHAR && c <= MAX_CHAR) {
            return (char) (MAX_CHAR - (c - MIN_CHAR));
        }
        return c;
    });
}
```

## 3. How are they defined?
The definition relies on the `applyTransform` method signature:

```java
private static String applyTransform(String s, Function<Character, Character> transform)
```

The second argument expects a `Function<Character, Character>`.
- **`Function`**: A standard Java interface (from `java.util.function`).
- **`<Character, Character>`**: It takes a `Character` as input and returns a `Character` as output.

The Lambda Expression `c -> { ... }` matches this signature exactly:
- `c` is the input Character.
- The code inside `{ ... }` calculates the result.
- It returns a Character.

## 4. Why did we choose Lambdas? (The "Why")

### A. To Avoid Code Duplication (DRY Principle)
Without lambdas, we would have to copy-paste the loop logic for every single algorithm:

**BAD (Without Lambdas):**
```java
// We have to write the loop manually for ROT13
public String rot13(String s) {
    StringBuilder sb = new StringBuilder();
    for(char c : s.toCharArray()) {
        // ... rot13 logic ...
        sb.append(newChar);
    }
    return sb.toString();
}

// We have to write the EXACT SAME loop again for Atbash
public String atbash(String s) {
    StringBuilder sb = new StringBuilder();
    for(char c : s.toCharArray()) {  // <--- Duplicate code!
        // ... atbash logic ...
        sb.append(newChar);          // <--- Duplicate code!
    }
    return sb.toString();
}
```

**GOOD (With Lambdas):**
We write the loop **ONCE** in a helper method (`applyTransform`), and we just inject the specific logic for the math using a lambda.

### B. Readability
It makes it very clear what is specific to the algorithm. When reading `encryptAtbash`, you only see the Atbash math logic. You don't get distracted by `StringBuilder` setup or `for` loops.

## Summary
- **Defined as**: `parameter -> { body }`
- **Used in**: `CypherTool.java` (helper methods).
- **Choice Reason**: To separate the **"Traversal Logic"** (looping through the string) from the **"Business Logic"** (encrypting a specific character).
