package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(42, calc.multiply(6, 7));
    }

    @Test
    @DisplayName("multiply: сөрөг үр дүн")
    void multiplyNegativeResult() {
        assertEquals(-15, calc.multiply(-3, 5));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(0, Integer.MAX_VALUE));
    }

    @Test
    @DisplayName("multiply: int overflow нь Java-ийн wraparound дүрмээр")
    void multiplyOverflowWrapsAccordingToIntSemantics() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: бутархай хэсгийг тэг рүү таслах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хоёр сөрөг тоо")
    void divideTwoNegativeNumbers() {
        assertEquals(4, calc.divide(-20, -5));
    }

    @Test
    @DisplayName("divide: int overflow үед хамгийн бага утгыг буцаах")
    void divideMinimumIntegerByNegativeOne() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2), 0.0);
    }

    @Test
    @DisplayName("percentOf: тэг хуваарьт тэг буцаах")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.0);
    }

    @Test
    @DisplayName("divide: тэг хуваарьт алдаа шидэх")
    void divideByZeroThrows() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }
}
