package calculator;

public enum WordSize {
    QWORD(64),
    DWORD(32),
    WORD(16),
    BYTE(8);

    public final int value;
    
    /**
     * @param value
     */
    private WordSize(int value) {
        this.value = value;
    }

    /**
     * @return Jedynki na wszystkich pozycjach mieszczących się w zakresie słowa, zera na pozostałych pozycjach
     */
    public long mask() {
        if (value == 64)
            return -1;
        return (1L << value) - 1;
    }

    /**
     * @return Zadeklarowaną nazwę instancji enumeratora
     */
    public String code() {
        return this.name();
    }
}
