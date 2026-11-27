package co.edu.udea.calidad.digitalbank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Money {

    private Money() {
    }

    /** "$ 120.000,00" (Colombian format shown by the frontend) to 120000.00 */
    public static BigDecimal fromScreen(String text) {
        String digits = text.replace('−', '-').replaceAll("[^0-9,\\-]", "").replace(',', '.');
        return of(digits);
    }

    public static BigDecimal of(String amount) {
        return new BigDecimal(amount).setScale(2, RoundingMode.UNNECESSARY);
    }
}
