package tax;

import model.Item;
import util.Roundoff;

public class SalesTax implements Taxes {
    private static final double SALES_TAX_RATE = 0.10;

    @Override
    public double calcTax(Item item) {
        if (item.isExempt()) {
            return 0.0;
        }
        return Roundoff.roundVal(item.getPrice() * SALES_TAX_RATE);
    }
}
