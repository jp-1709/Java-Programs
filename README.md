# Java Test Solutions

## Files Structure

- `Program1.java` - Calculator implementation
- `Program2.java` - Series generator (Problem 2)
- `Program3.java` - Modified series generator (Problem 3)
- `Program4.java` - Multiples counter (Problem 4)

### Problem 1: Calculator

A simple calculator class that performs:

- Addition
- Subtraction
- Multiplication
- Division

### Problem 2: Series Generator

Generates the first `a` odd numbers in sequence.

**Pattern:** For input `a`, output: `1, 3, 5, 7, ...` (a terms)

**Logic:** For input a, generates: 1, 3, 5, 7, ..., (2a-1)

### Problem 3: Modified Series Generator

Generates odd numbers with a special pattern where even inputs use (a-1) terms.

**Pattern:**

- For odd 'a': generates 'a' odd numbers
- For even 'a': generates 'a-1' odd numbers
- Special cases: a=1 and a=2 both return "1"

### Problem 4: Multiples Counter

Counts how many numbers in an array are divisible by each digit from 1 to 9.

**Returns:** HashMap with divisors (1-9) as keys and counts as values
