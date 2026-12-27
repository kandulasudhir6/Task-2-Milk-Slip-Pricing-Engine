# Task 2: Milk Slip Pricing Engine

## Description
This Java program reads `starter/data/golden_cases.csv`, processes only rows whose
`expected_status` is exactly `ACCEPTED`, calculates the milk amount with
`BigDecimal`, and compares the calculated amount with `expected_amount`.
It also prints every row that is not marked `ACCEPTED`, including its status
and the explanation in the `why` column.

## Requirements
- Java 11 or newer
- No external libraries are required

## Project structure
```text
Task-2-Milk-Slip-Pricing-Engine/
├── MilkSlipPricingEngine.java
├── README.md
├── output.txt
└── starter/
    └── data/
        └── golden_cases.csv
```

## How to run

Open a terminal in the project folder and run:

```bash
javac MilkSlipPricingEngine.java
java MilkSlipPricingEngine
```

The program looks for the CSV file at `starter/data/golden_cases.csv` by default.
You can also provide a different CSV path:

```bash
java MilkSlipPricingEngine path/to/golden_cases.csv
```

## Calculation rules
1. Parse the litres value from the CSV as `BigDecimal`.
2. Round litres to one decimal place using `RoundingMode.HALF_UP`.
3. Multiply the rounded litres by `expected_rate`.
4. Round the result to two decimal places using `RoundingMode.HALF_UP`.
5. Compare the result with `expected_amount` using `compareTo()`.

## Why BigDecimal instead of double?
To start the program, open a terminal in the project folder, compile the Java
file with `javac MilkSlipPricingEngine.java`, and run it with
`java MilkSlipPricingEngine`. I used `BigDecimal` because money needs exact
decimal arithmetic. A `double` stores many decimal fractions as approximate
binary values, which can cause small precision errors. `BigDecimal` lets the
program apply the required rounding rules explicitly. I use
`RoundingMode.HALF_UP` to round litres to one decimal place and the final amount
to two decimal places. This makes the calculated amount consistent with the
expected amount in the CSV file.

## Result
The supplied CSV contains 20 rows marked `ACCEPTED`. The total of their
calculated amounts is **Rs. 4,448.85**. The saved `output.txt` contains the
full row-by-row comparison and the rows whose status is not `ACCEPTED`.
