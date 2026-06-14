package com.campushire.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Student { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String name; private String email; private String branch; private Double cgpa; private String skills; private String resumeUrl; }
