package in.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
     private final Calculator cal = new Calculator();

      @Test void addi(){assertEquals(15,cal.add(10,5));}
     @Test void subs(){assertEquals(5,cal.sub(10,5));}
     @Test void multi(){assertEquals(50,cal.mul(10,5));}
     @Test void divide(){assertEquals(2,cal.div(10,5));}


}
