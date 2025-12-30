package com.hilton.reporting.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ReportDTO {

    private Long id;
    private String name;
    private LocalDateTime creationDate;
    private String content;
}
