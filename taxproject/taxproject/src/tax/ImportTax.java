package tax;

import model.Item;
import util.Roundoff;

public class ImportTax implements Taxes {
    private static final double IMPORT_DUTY_RATE = 0.05;

    @Override
    public double calcTax(Item item) {
        if (!item.isImported()) {
            return 0.0;
        }
        return Roundoff.roundVal(item.getPrice() * IMPORT_DUTY_RATE);
    }
}
