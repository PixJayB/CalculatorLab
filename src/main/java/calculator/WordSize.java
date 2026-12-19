package calculator;

public enum WordSize {
    QWORD {
        @Override
        public byte value() {
            return 64;
        }
    },
    DWORD {
        @Override
        public byte value() {
            return 32;
        }
    },
    WORD {
        @Override
        public byte value() {
            return 16;
        }
    },
    BYTE {
        @Override
        public byte value() {
            return 8;
        }
    };

    public abstract byte value();

    public String code() {
        return this.name();
    }
}
