package com.hilton.reporting.controller;

import com.hilton.reporting.domain.Report;
import com.hilton.reporting.dto.ReportDTO;
import com.hilton.reporting.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    private final ModelMapper modelMapper;

    @GetMapping
    public List<ReportDTO> getAllReports() {
        return reportService.getAllReports().stream()
                .map(report -> modelMapper.map(report, ReportDTO.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportDTO> getReportById(@PathVariable Long id) {
        return reportService.getReportById(id)
                .map(report -> ResponseEntity.ok(modelMapper.map(report, ReportDTO.class)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ReportDTO createReport(@RequestBody ReportDTO reportDTO) {
        Report report = modelMapper.map(reportDTO, Report.class);
        return modelMapper.map(reportService.createReport(report), ReportDTO.class);
    }
}
