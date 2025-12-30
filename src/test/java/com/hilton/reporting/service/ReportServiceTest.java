package com.hilton.reporting.service;

import com.hilton.reporting.domain.Report;
import com.hilton.reporting.repository.ReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

    @Mock
    private ReportRepository reportRepository;

    @InjectMocks
    private ReportServiceImpl reportService;

    @Test
    public void testGetReportById() {
        Report report = new Report();
        report.setId(1L);
        report.setName("Test Report");
        report.setCreationDate(LocalDateTime.now());
        report.setContent("Test Content");

        when(reportRepository.findById(1L)).thenReturn(Optional.of(report));

        Optional<Report> result = reportService.getReportById(1L);

        assertEquals("Test Report", result.get().getName());
    }
}
