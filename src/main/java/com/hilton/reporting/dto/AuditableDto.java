package com.hilton.reporting.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 2814408
 */
@Data
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
public abstract class AuditableDto {

	@Schema(description = "Created by", example = "admin or system")
	private String createdBy;

	@Schema(description = "Created date", example = "2025-12-25T10:00:00Z")
	private LocalDateTime createdDate;

	@Schema(description = "Updated by", example = "admin or system")
	private String updatedBy;

	@Schema(description = "Updated date", example = "2025-12-25T10:00:00Z")
	private LocalDateTime updatedDate;
}
