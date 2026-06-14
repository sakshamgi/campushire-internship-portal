package com.campushire.controller;
import com.campushire.model.Application; import com.campushire.service.ApplicationService; import lombok.RequiredArgsConstructor; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/applications") @RequiredArgsConstructor @CrossOrigin("*")
public class ApplicationController { private final ApplicationService applicationService; @GetMapping public List<Application> all(){return applicationService.all();} @PostMapping public Application apply(@RequestBody Application application){return applicationService.apply(application);} @PatchMapping("/{id}/status") public Application updateStatus(@PathVariable Long id,@RequestParam String status){return applicationService.updateStatus(id,status);} }
