package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}
