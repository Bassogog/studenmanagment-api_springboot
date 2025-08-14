package com.studentmanagment.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private LocalDate birth;
    // Stockera juste le nom du fichier ou son chemin relatif
    private String profilePicturePath;

    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments;
}

