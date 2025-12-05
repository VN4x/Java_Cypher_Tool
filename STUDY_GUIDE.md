# Cypher Tool: Study Guide for Java Students

## Introduction
This project demonstrates **character manipulation** and **modulo arithmetic** on the full set of printable characters.

## Key Concepts

### 1. The ASCII Table
Computers store text as numbers.
- The **Printable ASCII** range starts at 32 (` ` Space) and ends at 126 (`~` Tilde).
- This range contains **95** characters: A-Z, a-z, 0-9, and symbols (!, @, #, etc).

### 2. Modulo Arithmetic on a Custom Range
Unlike the simple `A-Z` (26 chars), our new "Alphabet" size is **95**.
To shift a character `C` by `N`:
1. **Zero-Index**: Subtract the start of the range (32). `offset = C - 32`.
2. **Shift**: Add the shift amount. `offset + N`.
3. **Wrap**: Use modulo 95. `(offset + N) % 95`.
4. **Restore**: Add the start back. `NewC = 32 + wrapped_offset`.

*Wait, what if the shift is negative (for decryption)?*
Java's `%` operator can return negative values for negative inputs.
- `(-5) % 95` is `-5` in Java.
- We want positive indices, so we add 95: `(-5 + 95) % 95 = 90`.

### 3. Updated Algorithms

#### ROT13 (ASCII Version)
- Shifts every printable character by 13.
- `A` -> `N`
- `1` -> `>` (Character 49 becomes 62)
- To Decrypt, we shift by **-13**.

#### Atbash (ASCII Mirror)
- Reverses the entire printable range.
- First char (32 ` `) <-> Last char (126 `~`).
- `A` (65) <-> `}` (125).

#### Caesar Cipher
- Standard shift of 3.
- works on numbers too: `0` (48) becomes `3` (51).

## Why this is "Robust"
By supporting the full printable range, users can encrypt passwords like `P@ssw0rd!` without leaving the symbols exposed.
