package com.example.crud.crud.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @Column(name = "sid")
    private Integer sid;

    @Column(name = "sname")
    private String sname;

    @Column(name = "dept")
    private Integer dept;

    @Column(name = "year")
    private Integer year;

    @Column(name = "course_a")
    private Integer courseA;

    @Column(name = "course_b")
    private Integer courseB;

    @Column(name = "course_c")
    private Integer courseC;
}
