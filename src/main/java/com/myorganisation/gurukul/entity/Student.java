package com.myorganisation.gurukul.entity;

import com.myorganisation.gurukul.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
    @SequenceGenerator(
            name = "student_seq",
            sequenceName = "STUDENT_SEQ",
            allocationSize = 1
    )
    private Long id;
    private String name;
    private String course;
    private String phone;
    private String mail;

    @Enumerated(EnumType.STRING)
    private Gender gender;
}
