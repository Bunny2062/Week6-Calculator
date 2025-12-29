package Week6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestCalculator {

    @Test
    public void testAddition() {
        calculator c = new calculator();
        assertEquals(5 , c.add(2, 3) , "My Name Is Saurab.");
        System.out.println("THis Do Pass The Test.");
    }
}
