package calculator;

public interface Number {

    /**
     * @return Przechowywana wartosc typu <code>long</code>
     */
    long longValue();

    /**
     * @param wordSize rozmiar słowa
     * 
     * @implSpec Propaguje odpowiedni bit znaku na bity poza rozmiarem słowa
     * 
     * @return <code>this</code>
     */
    Number trim(WordSize wordSize);

    /**
     * @param wordSize
     * @return prawdziwość równości bitu znaku i jedynki
     */
    boolean isNegative(WordSize wordSize);

    /**
     * @param v
     * @return 64-znakowy napis zawierający reprezentację bitową przechowywanej wartości
     */
    String bitRepresentation();

}