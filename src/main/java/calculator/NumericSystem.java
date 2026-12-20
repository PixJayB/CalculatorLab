package calculator;

public enum NumericSystem {
    BINARY(2, 4),
    OCTAL(8, 3),
    DECIMAL(10, 3),
    HEXADECIMAL(16, 4);

    public final int base;
    public final int spaceInterval;

    /**
     * @param base
     * @param spaceInterval
     */
    private NumericSystem(int base, int spaceInterval) {
        this.base = base;
        this.spaceInterval = spaceInterval;
    }

    /**
     * @return 3-literowy kod np. <b>DEC</b>
     */
    public String code() {
        return this.name().substring(0, 3);
    }

    /**
     * @param number
     * @param size
     * @return napis tworzony z zasadami opisanymi w specyfikacji
     * @see <a href=
     *      "https://github.com/PixJayB/CalculatorLab/blob/main/specyfikacja.md#wy%C5%9Bwietlanie-liczb">Specyfikacja
     *      wyświetlania napisów</a>
     */
    public String represent(Number number, WordSize size) {
        long value = number.longValue();
        String digits;
        boolean negative = value < 0;
        if (this == DECIMAL) {
            digits = Long.toString(value);
            if (negative) {
                digits = digits.substring(1);
            }
        } else {
            long raw = value & size.mask();
            digits = Long.toUnsignedString(raw, base).toUpperCase(java.util.Locale.ROOT);
            if (this == BINARY) {
                digits = "0".repeat((4 - digits.length() % 4) % 4) + digits;
            }
        }

        StringBuilder grouped = new StringBuilder();
        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && (digits.length() - i) % spaceInterval == 0) {
                grouped.append(' ');
            }
            grouped.append(digits.charAt(i));
        }
        return this == DECIMAL && negative ? "-" + grouped : grouped.toString();
    }

    /**
     * @param value
     * @return reprezentacja liczby w szerokości słowa <code>QWORD</code>
     */
    public String represent(Number value) {
        return represent(value, WordSize.QWORD);
    }
}
