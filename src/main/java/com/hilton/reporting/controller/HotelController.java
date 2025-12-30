package com.hilton.reporting.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hilton.reporting.dto.HotelDto;
import com.hilton.reporting.service.HotelService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * @author 2814408
 */
@RestController
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
@Tag(name = "Hotel Management", description = "APIs for managing hotel details")
public class HotelController {

	private final HotelService hotelService;

	@GetMapping(value = "/getAllHotelDetails", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all hotel details", description = "Returns a list of all hotel details in the system")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all hotel details")
	public ResponseEntity<List<HotelDto>> getAllHotelDetails() {
		return new ResponseEntity<>(hotelService.getAllHotelDetails(), HttpStatus.OK);
	}

	@GetMapping(value = "/getHotelByHotelCode/{hotelCode}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get booking by id", description = "Retrieve the booking details based on booking id")
	public ResponseEntity<HotelDto> getHotelDetailsByHotelCode(@PathVariable String hotelCode){
		return new ResponseEntity<>(hotelService.getHotelByHotelCode(hotelCode), HttpStatus.OK);
	}
}
