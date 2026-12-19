package calculator;

public enum NumericSystem {
    BINARY {
        @Override
        public byte base() {
            return 2;
        }

        @Override
        public byte spaceInterval() {
            return 4;
        }

        @Override
        public NegativeNumberRepresentation negativeNumberRepresentation() {
            return NegativeNumberRepresentation.TWOS_COMPLEMENT;
        }
        
        @Override
        public byte numberOfDigitsDivider() {
            return 4;
        }
    },
    OCTAL {
        @Override
        public byte base() {
            return 8;
        }

        @Override
        public byte spaceInterval() {
            return 3;
        }

        @Override
        public NegativeNumberRepresentation negativeNumberRepresentation() {
            return NegativeNumberRepresentation.TWOS_COMPLEMENT;
        }

        @Override
        public byte numberOfDigitsDivider() {
            return 1;
        }
    },
    DECIMAL {
        @Override
        public byte base() {
            return 10;
        }

        @Override
        public byte spaceInterval() {
            return 3;
        }

        @Override
        public NegativeNumberRepresentation negativeNumberRepresentation() {
            return NegativeNumberRepresentation.MINUS_SIGN;
        }

        @Override
        public byte numberOfDigitsDivider() {
            return 1;
        }
    },
    HEXADECIMAL {
        @Override
        public byte base() {
            return 16;
        }

        @Override
        public byte spaceInterval() {
            return 4;
        }

        @Override
        public NegativeNumberRepresentation negativeNumberRepresentation() {
            return NegativeNumberRepresentation.TWOS_COMPLEMENT;
        }

        @Override
        public byte numberOfDigitsDivider() {
            return 1;
        }
    };

    public abstract byte base();

    public abstract byte spaceInterval();

    public abstract NegativeNumberRepresentation negativeNumberRepresentation();

    public abstract byte numberOfDigitsDivider();

    public String code() {
        return this.name().substring(0, 3);
    }

    public static enum NegativeNumberRepresentation {
        MINUS_SIGN, TWOS_COMPLEMENT;
    }

    public String representStandard(long value) {
        return represent(value, WordSize.QWORD);
    }

    public String represent(long value) {
        return represent(value, WordSize.QWORD);
    }

    public String represent(long value, WordSize size) {
        String digits;
        boolean negative = value < 0;
        if (this == DECIMAL) {
            digits = Long.toString(value);
            if (negative) {
                digits = digits.substring(1);
            }
        } else {
            int bits = size.value();
            long raw = bits == 64 ? value : value & ((1L << bits) - 1);
            digits = Long.toUnsignedString(raw, base()).toUpperCase(java.util.Locale.ROOT);
            if (this == BINARY) {
                digits = "0".repeat((4 - digits.length() % 4) % 4) + digits;
            }
        }

        StringBuilder grouped = new StringBuilder();
        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && (digits.length() - i) % spaceInterval() == 0) {
                grouped.append(' ');
            }
            grouped.append(digits.charAt(i));
        }
        return this == DECIMAL && negative ? "-" + grouped : grouped.toString();
    }
}
