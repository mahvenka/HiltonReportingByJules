package com.hilton.reporting.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name = "hotels", schema = "REPORTING")
public class Hotel extends Auditable {

	@Id
	@Column(name = "hotel_code")
	private String hotelCode;

	@Column(name = "hotel_name", nullable = false)
	private String hotelName;

	@Column(name = "address", nullable = false)
	private String hotelAddress;

	@Column(name = "city", nullable = false)
	private String city;

	@Column(name = "state", nullable = false)
	private String state;

	@Column(name = "country", nullable = false)
	private String country;

	@Column(name = "postal_code", nullable = false)
	private String postalCode;

	@Column(name = "phone", nullable = false)
	private String phone;

	@Column(name = "email", nullable = false)
	private String email;

	@Column(name = "is_active", nullable = false)
	private Boolean isActive;
}
