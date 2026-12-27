import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MilkSlipPricingEngine {

    public static void main(String[] args) {
        Path csvPath = args.length > 0
                ? Path.of(args[0])
                : Path.of("starter", "data", "golden_cases.csv");

        BigDecimal total = BigDecimal.ZERO;
        int acceptedCount = 0;
        int refusedCount = 0;

        try {
            List<String> lines = Files.readAllLines(csvPath, StandardCharsets.UTF_8);

            System.out.println("Task 2: Milk Slip Pricing Engine");
            System.out.println();
            System.out.println("ACCEPTED DELIVERIES");
            System.out.printf("%-6s %-12s %-12s %-12s %-8s%n",
                    "Case", "Rounded L", "Rate", "Our Amount", "Check");

            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isBlank()) {
                    continue;
                }

                // The final field (why) is kept together if it contains commas.
                String[] fields = line.split(",", 11);
                if (fields.length < 11) {
                    System.out.println("Skipping malformed CSV row " + (i + 1));
                    continue;
                }

                String caseId = fields[0].trim();
                String status = fields[7].trim();
                String why = fields[10].trim();

                if ("ACCEPTED".equals(status)) {
                    BigDecimal litres = new BigDecimal(fields[3].trim())
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal rate = new BigDecimal(fields[8].trim());
                    BigDecimal expectedAmount = new BigDecimal(fields[9].trim());

                    BigDecimal amount = litres.multiply(rate)
                            .setScale(2, RoundingMode.HALF_UP);

                    boolean correct = amount.compareTo(expectedAmount) == 0;
                    System.out.printf("%-6s %-12s %-12s %-12s %-8s%n",
                            caseId, litres.toPlainString(), rate.toPlainString(),
                            amount.toPlainString(), correct ? "OK" : "WRONG");

                    if (!correct) {
                        System.out.println("  Expected: " + expectedAmount.toPlainString());
                    }

                    total = total.add(amount);
                    acceptedCount++;
                } else {
                    refusedCount++;
                    // CAPPED is also shown here because this task asks for rows
                    // whose status is not exactly ACCEPTED.
                }
            }

            System.out.println();
            System.out.println("ROWS NOT MARKED ACCEPTED");
            System.out.printf("%-6s %-22s %s%n", "Case", "Status", "Why");

            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isBlank()) {
                    continue;
                }

                String[] fields = line.split(",", 11);
                if (fields.length < 11) {
                    continue;
                }

                String status = fields[7].trim();
                if (!"ACCEPTED".equals(status)) {
                    System.out.printf("%-6s %-22s %s%n",
                            fields[0].trim(), status, fields[10].trim());
                }
            }

            System.out.println();
            System.out.println("Accepted rows checked: " + acceptedCount);
            System.out.println("Rows not marked ACCEPTED: " + refusedCount);
            System.out.println("Total of accepted amounts: Rs. " + total.setScale(2).toPlainString());

            if (acceptedCount != 20) {
                System.out.println("WARNING: Expected 20 ACCEPTED rows.");
            }
        } catch (IOException e) {
            System.err.println("Could not read CSV file: " + csvPath);
            System.err.println("Check that starter/data/golden_cases.csv exists.");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.err.println("A numeric value in the CSV could not be parsed.");
            e.printStackTrace();
        }
    }
}
