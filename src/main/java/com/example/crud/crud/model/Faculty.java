package com.example.crud.crud.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "faculty")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faculty {
    @Id
    @Column(name = "fid")
    private Integer fid;

    @Column(name = "fname")
    private String fname;

    @Column(name = "course")
    private Integer course;

    @Column(name = "dept")
    private Integer dept;

    @Column(name = "class_room")
    private Integer classRoom;
}
