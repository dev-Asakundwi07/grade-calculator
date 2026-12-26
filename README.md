# Grade Calculator

A Java console application that takes marks for several subjects and shows each grade, the average, the overall symbol and pass or fail status.

## Features

- Works with any number of subjects
- Shows a symbol for each mark
- Rejects non-numeric input and marks outside 0–100, then asks again
- Calculates the average and pass/fail status

## Grading Scale

| Mark | Symbol |
|---|---|
| 75 and above | A (Distinction) |
| 70 to below 75 | B |
| 60 to below 70 | C |
| 50 to below 60 | D |
| Below 50 | F |

An average of 50 or more is a pass.

## How to Run

Requires JDK 8 or later.

```bash
javac GradeCalculator.java
java GradeCalculator
```

## Example

```text
=== Simple Grade Calculator ===
How many modules/subjects? 2
Enter mark for subject 1 (0-100): 80
  Grade: A (Distinction)
Enter mark for subject 2 (0-100): 60
  Grade: C

Average: 70.00%
Overall Symbol: B
Status: Pass
```

## Author

Asakundwi Mpete  
Computer Science Student at TUT
