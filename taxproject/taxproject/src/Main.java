import model.Basket;
import service.Receipt;
import tax.ImportTax;
import tax.SalesTax;
import tax.TaxCalculator;
import tax.Taxes;
import service.Parser;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Parser parser = new Parser();
        List<Taxes> taxTypes = Arrays.asList(new SalesTax(), new ImportTax());
        TaxCalculator calculator = new TaxCalculator(taxTypes);

        System.out.println("Tax Calculator");
        System.out.println("Enter items");
        System.out.println("Press Enter on empty line to finish your basket");

        while (true) {
            List<String> inputLines = new ArrayList<>();
            System.out.println("Enter basket items:");

            while (true) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    break;
                }
                inputLines.add(line);
            }

            if (inputLines.isEmpty()) {
                System.out.println("No items entered.\n");
                continue;
            }

            Basket basket = parser.parse(inputLines.toArray(new String[0]));
            Receipt receipt = new Receipt(basket, calculator);

            System.out.println("\nReceipt:");
            receipt.printReceipt();
            System.out.println();
        }
    }
}
