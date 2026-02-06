package com.pattern.recognition.model;

import java.util.Objects;

public class AngularCoefficient {
    private final int dx;
    private final int dy;

    public AngularCoefficient(int deltaX, int deltaY) {
        // semplifico dx e dy così saranno uguali i coefficienti multipli
        int common = greatestCommonDenom(Math.abs(deltaX), Math.abs(deltaY));
        int simplifiedDx = deltaX / common;
        int simplifiedDy = deltaY / common;

        // "normalizzo" i segni
        // potrei avere stessi coeff. angulari ma con segni differenti perché i punti relativi
        // si trovano in quadranti opposti (1° con 3° e 2° con 4°) e per convenzione "porto" il coeff
        // col segno negativo nella parte positiva
        // nel caso di rette verticali (dx=0) il discorso è simile cioè i dy negativi diventano positivi
        if (simplifiedDx < 0 || (simplifiedDx == 0 && simplifiedDy < 0)) {
            this.dx = -simplifiedDx;
            this.dy = -simplifiedDy;
        } else {
            this.dx = simplifiedDx;
            this.dy = simplifiedDy;
        }
    }

    // algoritmo di euclide
    private int greatestCommonDenom(int dividend, int divisor) {
        while (divisor != 0) {
            int remainder = dividend % divisor;
            dividend = divisor;
            divisor = remainder;
        }

        return dividend;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        AngularCoefficient that = (AngularCoefficient) o;

        return dx == that.dx && dy == that.dy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return String.format("(%d, %d)", dx, dy);
    }
}