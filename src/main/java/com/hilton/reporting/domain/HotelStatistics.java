package com.hilton.reporting.domain;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author 2814408
 */
@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "hotel_statistics_dashboard", schema = "REPORTING")
public class HotelStatistics extends Auditable {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dashboard_id")
    private Integer dashboardId;

    @Column(name = "report_type", nullable = false)
    private String reportType;

    @Column(name = "report_year", nullable = false)
    private Integer reportYear;

    @Column(name = "period", nullable = false)
    private String period;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hotel_code", nullable = false)
    private Hotel hotel;

    @Column(name = "report_date", nullable = false)
    private LocalDate reportDate;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "description_id", nullable = false)
	private ReportDescriptions repoDescp;

    @Column(name = "reference_number", nullable = false)
    private String referenceNumber;

    @Column(name = "file_path", nullable = false)
    private String filePath;
}
