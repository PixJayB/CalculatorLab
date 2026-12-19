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
        String string = "";
        byte spaceIntervalCounter = 0;
        byte digitsWritten = 0;
        while (value != 0 || digitsWritten % this.numberOfDigitsDivider() != 0) {
            digitsWritten++;
            byte remainder = (byte) (value % this.base());
            value = value / this.base();

            if (spaceIntervalCounter == this.spaceInterval()) {
                string = " " + string;
                spaceIntervalCounter = 0;
            } else
                spaceIntervalCounter++;
            string = getDigit(remainder) + string;
        }
        return string.toString().toUpperCase();
    }

    private char getDigit(byte b) {
        if (b < 10) {
            return (char)('0' + b);
        }
        else return (char)('a' + b - 10); 
        // return '#';
    }
    public String represent(long v) {

        return switch (this.negativeNumberRepresentation()) {
            case MINUS_SIGN -> (v >= 0) ? this.representStandard(v) : ("- " + this.representStandard(-v));
            case TWOS_COMPLEMENT -> this.representStandard(v);
        };
    }
}
