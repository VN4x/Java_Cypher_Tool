# CypherTool Application Pseudocode Outline

## Class Main
- main(String[] args)

## Class InputData
- Fields: operation, cipher, message, key
- Constructor InputData(String operation, String cipher, String message, String key)

## Class CypherTool
- main(String[] args)
- getInput(Scanner scanner)
- processInput(InputData input)
- getCipherName(String cipher)
- applyTransform(String input, Function<Character, Character> transform)
- encryptRot13(String s)
- decryptRot13(String s)
- encryptAtbash(String s)
- decryptAtbash(String s)
- encryptXor(String s, String key)
- decryptXor(String encoded, String key)
## Lambda-Based Implementations

### applyTransform Method

This method uses a lambda function to transform each character in the input string.

Pseudocode:

```
function applyTransform(input: String, transform: Function<Character, Character>) -> String:
    result = new StringBuilder()
    for each char c in input.toCharArray():
        result.append(transform.apply(c))
    return result.toString()
```

### ROT13 Cipher

ROT13 encryption and decryption use applyTransform with lambdas for character shifting.

#### Encrypt ROT13

```
function encryptRot13(s: String) -> String:
    return applyTransform(s, lambda c -> {
        if (c >= 32 && c <= 126) {  // printable ASCII
            offset = 13
            moved = (c - 32 + offset) % 95
            if (moved < 0) moved += 95
            return (char)(moved + 32)
        } else {
            return c
        }
    })
```

#### Decrypt ROT13

```
function decryptRot13(s: String) -> String:
    return applyTransform(s, lambda c -> {
        if (c >= 32 && c <= 126) {  // printable ASCII
            offset = -13
            moved = (c - 32 + offset) % 95
            if (moved < 0) moved += 95
            return (char)(moved + 32)
        } else {
            return c
        }
    })
```

### Atbash Cipher

Atbash uses applyTransform with a lambda for mapping characters.

#### Encrypt Atbash

```
function encryptAtbash(s: String) -> String:
    return applyTransform(s, lambda c -> {
        if (c >= 32 && c <= 126) {
            return (char)(158 - c)
        } else {
            return c
        }
    })
```

#### Decrypt Atbash

Decrypt is identical since Atbash is symmetric.

```
function decryptAtbash(s: String) -> String:
    return encryptAtbash(s)  // Same as encrypt
```

### XOR Cipher

XOR uses streams for byte-level operations.

#### Encrypt XOR

```
function encryptXor(s: String, key: String) -> String:
    inputBytes = s.getBytes(ASCII)
    keyBytes = key.getBytes(ASCII)
    resultBytes = new ByteBuffer(inputBytes.length)
    IntStream.range(0, inputBytes.length).forEach(i ->
        resultBytes.put((byte)(inputBytes[i] ^ keyBytes[i % keyBytes.length]))
    )
    return Base64.encodeToString(resultBytes.array())
```

#### Decrypt XOR

```
function decryptXor(encoded: String, key: String) -> String:
    try:
        inputBytes = Base64.decode(encoded)
        keyBytes = key.getBytes(ASCII)
        resultBytes = new ByteBuffer(inputBytes.length)
        IntStream.range(0, inputBytes.length).forEach(i ->
            resultBytes.put((byte)(inputBytes[i] ^ keyBytes[i % keyBytes.length]))
        )
        return new String(resultBytes.array(), ASCII)
    catch Exception:
        return "Invalid Base64 input."
```