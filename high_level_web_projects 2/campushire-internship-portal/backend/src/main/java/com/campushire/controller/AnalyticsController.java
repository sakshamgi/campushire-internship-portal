package com.campushire.controller;
import com.campushire.repository.*; import lombok.RequiredArgsConstructor; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/analytics") @RequiredArgsConstructor @CrossOrigin("*")
public class AnalyticsController { private final StudentRepository studentRepository; private final JobRepository jobRepository; private final ApplicationRepository applicationRepository; @GetMapping("/summary") public Map<String,Long> summary(){return Map.of("students",studentRepository.count(),"jobs",jobRepository.count(),"applications",applicationRepository.count());} }
