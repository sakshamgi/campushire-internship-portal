package com.campushire.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Job { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String company; private String title; private String location; private String requiredSkills; private Double minCgpa; private String stipend; }
