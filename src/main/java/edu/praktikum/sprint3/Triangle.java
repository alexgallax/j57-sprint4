package edu.praktikum.sprint3;

import java.util.List;

import static edu.praktikum.sprint3.TriangleType.EQUILATERAL;
import static edu.praktikum.sprint3.TriangleType.ISOSCELES;

// https://learngitbranching.js.org/
public class Triangle {

    private final int side1;
    private final int side2;
    private final int side3;

    public Triangle(int side1, int side2, int side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public int perimeter() {
        return side1 + side2 + side3;
    }

    public long square() {
        double halfPerimeter = perimeter() / 2.0;

        return Math.round(Math.sqrt(halfPerimeter
                * (halfPerimeter - side1)
                * (halfPerimeter - side2)
                * (halfPerimeter - side3)));
    }

    public int maxSide() {
        int max = side1;
        for (int side : new int[] { side2, side3 }) {
            if (side > max) {
                max = side;
            }
        }
        return max;
    }

    public boolean hasSideWithLength(int length) {
        return List.of(side1, side2, side3).contains(length);
    }

    public boolean hasType(TriangleType type) {
        if (type.equals(EQUILATERAL)
                && side1 == side2 && side2 == side3) {
            return true;
        } else return type.equals(ISOSCELES)
                && ((side1 == side2) || (side2 == side3) || (side1 == side3)
        );
    }
}
