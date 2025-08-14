package com.studentmanagment.demo.EnrollmentDTO;

public class EnrollmentDTO {
    public Long id;
    public String startDate;
    public String endDate;
    public LevelDTO level;
    public SpecialtyDTO specialty;
    public StudentDTO student;

    public static class LevelDTO {
        public Long id;
        public String description;
    }
    public static class SpecialtyDTO {
        public Long id;
        public String name;
    }
    public static class StudentDTO {
        public Long id;
        public String firstName;
        public String lastName;
    }
}