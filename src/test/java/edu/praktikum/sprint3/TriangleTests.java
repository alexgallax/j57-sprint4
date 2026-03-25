package edu.praktikum.sprint3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TriangleTests {

    @ParameterizedTest(name = "Треугольник имеет сторону с длиной {0}")
    @ValueSource(ints = { 2, 3, 4 })
    public void hasSideWithLengthTest(int expectedResult) {
        Triangle triangle = new Triangle(2, 3, 4);
        assertTrue(triangle.hasSideWithLength(expectedResult));
    }

    @ParameterizedTest(name = "Треугольник имеет тип {0}")
    @EnumSource(TriangleType.class)
    public void hasTypeTest(TriangleType type) {
        Triangle triangle = new Triangle(3, 3, 3);
        assertTrue(triangle.hasType(type));
    }

    @ParameterizedTest(name = "Треугольник со сторонами {0}, {1}, {2} имеет периметр {3}")
    @MethodSource("data")
    public void perimeterTest(int side1, int side2, int side3, int expectedResult) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedResult, triangle.perimeter());
    }

    public static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of(2, 3, 4, 9),
                Arguments.of(15, 18, 17, 50),
                Arguments.of(5, 7, 6, 18)
        );
    }

    @ParameterizedTest(name = "Треугольник со сторонами {0}, {1}, {2} имеет площадь {3}")
    @CsvSource(
            value = {
                    "2,3,4,3",
                    "3,3,4,4"
            }
    )
    public void squareTest(int side1, int side2, int side3, int expectedResult) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedResult, triangle.square());
    }

    @ParameterizedTest(name = "Треугольник со сторонами {0}, {1}, {2} имеет площадь {3}")
    @CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
    public void maxSideTest(int side1, int side2, int side3, int expectedResult) {
        Triangle triangle = new Triangle(side1, side2, side3);
        assertEquals(expectedResult, triangle.maxSide());
    }
}
