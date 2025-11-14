package com.example.crud.crud.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Course")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @Column(name = "cid")
    private Integer cid;

    @Column(name = "cname")
    private String cname;

    @Column(name = "faculty")
    private String faculty;

    @Column(name = "credit")
    private Integer credit;

    @Column(name = "type")
    private Integer type;

    @Column(name = "slot")
    private Integer slot;

    @Column(name = "no_enrolled")
    private Integer noEnrolled;
}
