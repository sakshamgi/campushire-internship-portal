package com.campushire.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Application { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String status; private LocalDateTime appliedAt; @ManyToOne private Student student; @ManyToOne private Job job; }
