package com.hilton.reporting.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author 2814408
 */
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Hotel Details")
public class HotelDto extends AuditableDto {

	@Schema(description = "Unique identifier of the hotel")
	@NotNull(message = "Hotel Code is required. It must be an unique identifier")
	private String hotelCode;

	@Schema(description = "Hotel Name", example = "Hilton New York Downtown")
	@Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
	@NotNull(message = "Booking status cannot be null")
	private String hotelName;

	@Schema(description = "Hotel Address", example = "123 Financial District, Wall Street")
	@NotNull(message = "Hotel Address cannot be null")
	private String hotelAddress;

	@Schema(description = "Hotel City", example = "New York")
	@NotNull(message = "Hotel City cannot be null")
	private String city;

	@Schema(description = "Hotel State", example = "New York")
	@NotNull(message = "Hotel State cannot be null")
	private String state;

	@Schema(description = "Hotel Country", example = "USA")
	@NotNull(message = "Hotel Country cannot be null")
	private String country;

	@Schema(description = "Hotel Postal Code", example = "10005")
	@NotNull(message = "Hotel Postal Code cannot be null")
	private String postalCode;

	@Schema(description = "Hotel Phone Number", example = "+1-212-555-0123")
	@NotNull(message = "Hotel Phone Number cannot be null")
	private String phone;

	@Schema(description = "Hotel Email Address", example = "nyc.downtown@hilton.com")
	@NotNull(message = "Hotel Email Address cannot be null")
	private String email;

	@Schema(description = "Is Active", example = "TRUE or FALSE")
	@NotNull(message = "Is Active cannot be null")
	private Boolean isActive;
}
