import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import calculator.Example;

/** 
 * Tu z lewej w IntelIJ z lewej powinna byc zielona strzaleczka "Wykonaj wszystkie testy"
*/
public class ExampleTest {
    
    /**
     * A tu strzaleczka "wykonaj tylko 1 test"
     */
    @Test
    public void methodTest()
    {
        assertEquals(42,Example.method());
    }
}
