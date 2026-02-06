package com.pattern.recognition.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class PointDTO implements Comparable<PointDTO> {
    @NotNull(message = "La coordinata x è obbligatoria")
    private Integer x;

    @NotNull(message = "La coordinata y è obbligatoria")
    private Integer y;

    public PointDTO() {
    }

    public PointDTO(Integer x, Integer y) {
        this.x = x;
        this.y = y;
    }

    public Integer getX() {
        return x;
    }

    public void setX(Integer x) {
        this.x = x;
    }

    public Integer getY() {
        return y;
    }

    public void setY(Integer y) {
        this.y = y;
    }

    @Override
    public int compareTo(PointDTO other) {
        if (!this.x.equals(other.x)) {
            return this.x.compareTo(other.x);
        }

        return this.y.compareTo(other.y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        PointDTO pointDTO = (PointDTO) o;

        return Objects.equals(x, pointDTO.x) && Objects.equals(y, pointDTO.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }
}