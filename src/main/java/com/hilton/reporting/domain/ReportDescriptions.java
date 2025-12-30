package com.hilton.reporting.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "report_descriptions", schema = "REPORTING")
public class ReportDescriptions extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "description_id")
    private Integer descriptionId;

    @Column(name = "description_name")
    private String descriptionName;

    @Column(name = "description_details")
    private String descriptionDetails;

    @Column(name = "module_name")
    private String moduleName;

    @Column(name = "is_active")
    private boolean isActive;
}
