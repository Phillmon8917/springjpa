package org.example;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity(name = "Course")
@Table(
        name = "Course",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_course",
                        columnNames = "name"
                )
        }
)
public class Course
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            name = "Id",
            updatable = false
    )
    private Long id;

    @Column(
            name = "name",
            columnDefinition = "TEXT",
            nullable = false
    )
    private String name;

    @Column(
            name = "price",
            nullable = false,
            columnDefinition = "Decimal(17,2)"
    )
    private Double price;

    @Column(
            name = "year",
            nullable = false
    )
    private Integer year;

    @Column(
            name = "createdOn",
            nullable = false
    )
    private LocalDateTime createdOn = LocalDateTime.now();

    public Course(String name, Double price, Integer year)
    {
        this.name = name;
        this.price = price;
        this.year = year;
    }

    @Override
    public String toString()
    {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", year=" + year +
                ", createdOn=" + createdOn +
                '}';
    }
}
