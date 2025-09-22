package tax;

import model.Item;
import java.util.List;

public class TaxCalculator {
    private final List<Taxes> taxTypes;

    public TaxCalculator(List<Taxes> taxTypes) {
        this.taxTypes = taxTypes;
    }

    public double calcTotal(Item item) {
        return taxTypes.stream()
                .mapToDouble(t -> t.calcTax(item))
                .sum();
    }
}
