package com.hilton.reporting.controller;

import com.hilton.reporting.domain.Report;
import com.hilton.reporting.dto.ReportDTO;
import com.hilton.reporting.service.ReportService;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ReportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReportService reportService;

    @Autowired
    private ModelMapper modelMapper;

    @Test
    public void testGetReportById() throws Exception {
        Report report = new Report();
        report.setId(1L);
        report.setName("Test Report");
        report.setCreationDate(LocalDateTime.now());
        report.setContent("Test Content");

        ReportDTO reportDTO = new ReportDTO();
        reportDTO.setId(1L);
        reportDTO.setName("Test Report");
        reportDTO.setCreationDate(LocalDateTime.now());
        reportDTO.setContent("Test Content");

        when(reportService.getReportById(1L)).thenReturn(Optional.of(report));

        mockMvc.perform(get("/api/reports/1"))
                .andExpect(status().isOk());
    }
}
