package com.hilton.reporting.service;

import com.hilton.reporting.domain.Report;

import java.util.List;
import java.util.Optional;

public interface ReportService {
    List<Report> getAllReports();
    Optional<Report> getReportById(Long id);
    Report createReport(Report report);
}
