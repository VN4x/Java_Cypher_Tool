# Cypher Tool Group Presentation

## Slide 1: Introduction
- **Project**: Java Cypher Tool
- **Goal**: Create an interactive CLI to Encrypt and Decrypt messages.
- **Team Focus**: Clean code, robust validation, and modular design.

## Slide 2: Supported Algorithms
1. **ROT13**
   - The "Hello World" of cryptography.
   - Shifts letters by 13 positions.
   - Symmetric: Encrypt(x) == Decrypt(x).
2. **Atbash**
   - Ancient Hebrew cipher.
   - Reverses alphabet (A <-> Z).
3. **Caesar Cipher (Custom Choice)**
   - Shift by 3.
   - Classic historical technique.

## Slide 3: Technical Highlights
- **Input Validation**: No crashes! Handles non-numbers and empty strings gracefully.
- **Code Reuse**: Implemented a shared `applyTransform` method.
  - Reduces duplication.
  - Uses Java's `Function` interface (Introduction to Functional Programming).
- **Separation of Concerns**: Logic is separated from the main loop structure.

## Slide 4: Demo
*Time to switch to the terminal and show the tool in action!*
1. Show "Encrypt" -> "ROT13".
2. Show "Decrypt" -> "ROT13" (to get original text back).
3. Show Error Handling (typing "abc" instead of "1").

## Slide 5: Why Not MD5?
- We considered MD5 (hashing).
- **Reason to exclude**: Hashing is one-way.
- **Requirement**: Tool needs "Encrypt" AND "Decrypt".
- **Verdict**: We prioritized reversible algorithms to ensure full functionality.

## Slide 6: Q&A
- Questions about the logic?
- Future improvements (GUI, File I/O)?
