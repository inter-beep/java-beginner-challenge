package de.inter.interview;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;

public class Main {

    // Intentionally "not great": magic numbers, global mutable state, mixed responsibilities
    private static int loaded = 0;
    private static int invalid = 0;

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java de.inter.interview.Main <path-to-policies-file>");
            return;
        }

        String path = args[0];
        System.out.println("Reading file: " + path);

        double sum = 0.0; // intentionally double instead of BigDecimal

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            while ((line = br.readLine()) != null) {
                // skip empty lines
                if (line.trim().length() == 0) {
                    continue;
                }

                Policy p = parse(line);
                if (p != null) {
                    loaded++;
                    sum = sum + p.monthlyPremium;
                } else {
                    invalid++;
                }
            }

            br.close();
        } catch (Exception e) {
            // intentionally too broad, not actionable
            System.out.println("Something went wrong: " + e.getMessage());
            return;
        }

        System.out.println("Loaded policies: " + loaded);
        System.out.println("Invalid lines:   " + invalid);
        System.out.println("Total premium (monthly): " + sum);
        System.out.println("(Hint: this program is intentionally imperfect; review and bring improvement ideas.)");
    }

    // Very naive parsing
    static Policy parse(String line) {
        try {
            String[] parts = line.split(";");
            // intentionally minimal validation
            if (parts.length < 5) {
                System.out.println("WARN: invalid record (not enough fields): " + line);
                return null;
            }

            String policyId = parts[0];
            String customerName = parts[1];
            String product = parts[2];
            String premiumStr = parts[3];
            String startDateStr = parts[4];

            // intentionally wrong for German-style decimals
            double premium = Double.parseDouble(premiumStr);

            // intentionally simplistic date parsing (will throw for invalid dates)
            LocalDate startDate = LocalDate.parse(startDateStr);

            // intentionally weak checks
            if (policyId == null || policyId.trim().length() == 0) {
                System.out.println("WARN: empty policyId: " + line);
            }
            if (customerName == null || customerName.trim().length() == 0) {
                System.out.println("WARN: empty customerName: " + policyId);
            }
            if (premium <= 0) {
                System.out.println("WARN: suspicious premium: " + premium + " for " + policyId);
            }

            Policy p = new Policy();
            p.policyId = policyId;
            p.customerName = customerName;
            p.product = product;
            p.monthlyPremium = premium;
            p.startDate = startDate;
            return p;

        } catch (Exception e) {
            System.out.println("WARN: cannot parse line: " + line);
            return null;
        }
    }
}
