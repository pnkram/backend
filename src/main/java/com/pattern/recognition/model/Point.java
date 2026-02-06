package com.pattern.recognition.model;

import com.pattern.recognition.dto.PointDTO;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "points")
public class Point {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int x;
    private int y;

    public Point() {
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static Point fromDTO(PointDTO dto) {
        return new Point(dto.getX(), dto.getY());
    }

    public PointDTO toDTO() {
        return new PointDTO(this.x, this.y);
    }

    public Long getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Point that = (Point) o;

        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}