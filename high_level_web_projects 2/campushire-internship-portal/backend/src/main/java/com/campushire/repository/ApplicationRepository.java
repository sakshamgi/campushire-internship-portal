package com.campushire.repository;
import com.campushire.model.Application; import org.springframework.data.jpa.repository.JpaRepository;
public interface ApplicationRepository extends JpaRepository<Application, Long> { }
