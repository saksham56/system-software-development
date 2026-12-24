import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class TriangleTest {
    @Test
    void defaultConstructorMakesEquilateralOfLengthOne() {
        Triangle t = new Triangle();
        assertTrue(t.isEquilateral());
        assertEquals(3, t.getPerimeter());
    }

    @Test
    void singleLengthConstructorMakesEquilateral() {
        Triangle t = new Triangle(5);
        assertTrue(t.isEquilateral());
        assertEquals(15, t.getPerimeter());
    }

    @Test
    void threeLengthConstructorSetsAllSides() {
        Triangle t = new Triangle(3, 4, 5);
        assertTrue(t.isScalene());
        assertEquals(12, t.getPerimeter());
    }

    @Test
    void constructorsTurnNegativeLengthsPositive() {
        assertEquals(12, new Triangle(-3, -4, -5).getPerimeter());
        assertEquals(15, new Triangle(-5).getPerimeter());
    }

    @ParameterizedTest
    @CsvSource({"2,2,3", "3,2,2", "2,3,2"})
    void isIsoscelesTrueForEachPairOfEqualSides(int a, int b, int c) {
        Triangle t = new Triangle(a, b, c);
        assertTrue(t.isIsosceles());
        assertFalse(t.isEquilateral());
        assertFalse(t.isScalene());
    }

    @Test
    void equilateralIsNotIsoscelesOrScalene() {
        Triangle t = new Triangle(4);
        assertTrue(t.isEquilateral());
        assertFalse(t.isIsosceles());
        assertFalse(t.isScalene());
    }

    @ParameterizedTest
    @CsvSource({"3,4,5", "7,8,9", "1,2,3"})
    void scaleneHasNoEqualSides(int a, int b, int c) {
        Triangle t = new Triangle(a, b, c);
        assertTrue(t.isScalene());
        assertFalse(t.isIsosceles());
        assertFalse(t.isEquilateral());
    }

    @Test
    void isEquilateralFalseWhenOnlyFirstTwoEqual() {
        assertFalse(new Triangle(2, 2, 3).isEquilateral());
    }

    @Test
    void setSidesThreeValues() {
        Triangle t = new Triangle();
        t.setSides(6, 7, -8);
        assertEquals(21, t.getPerimeter());
        assertTrue(t.isScalene());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, -10})
    void setSidesOneValueMakesEquilateral(int length) {
        Triangle t = new Triangle();
        t.setSides(length);
        assertTrue(t.isEquilateral());
        assertEquals(Math.abs(length) * 3, t.getPerimeter());
    }

    @Test
    void setSidesTwoValuesMakesIsosceles() {
        Triangle t = new Triangle();
        t.setSides(5, 3);
        assertTrue(t.isIsosceles());
    }

    @Test
    void setSidesTwoEqualValuesIsNotScalene() {
        Triangle t = new Triangle();
        t.setSides(4, 4);
        assertFalse(t.isScalene());
        assertTrue(t.isEquilateral());
    }

    @Test
    void copyIsIndependentOfOriginal() {
        Triangle original = new Triangle(3, 4, 5);
        Triangle copy = original.copy();
        assertNotSame(original, copy);
        copy.setSides(10);
        assertEquals(12, original.getPerimeter());
        assertEquals(30, copy.getPerimeter());
    }

    @Test
    void perimeterAddsAllThreeSides() {
        assertEquals(6, new Triangle(1, 2, 3).getPerimeter());
    }

    @Test
    void averageLengthOfSides() {
        assertEquals(2, new Triangle(1, 2, 3).getAverageLength());
        assertEquals(4, new Triangle(3, 4, 5).getAverageLength());
    }

    @RepeatedTest(5)
    void perimeterOfRandomEquilateral() {
        int length = (int) (Math.random() * 100) + 1;
        assertEquals(length * 3, new Triangle(length).getPerimeter());
    }

    @Test
    void perimeterOverflowsWithHugeSides() {
        Triangle t = new Triangle(1_000_000_000);
        assertTrue(t.getPerimeter() < 0, "int overflow gives a negative perimeter");
    }
}
