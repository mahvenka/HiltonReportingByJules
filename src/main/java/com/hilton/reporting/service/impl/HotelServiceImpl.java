package com.hilton.reporting.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.hilton.reporting.domain.Hotel;
import com.hilton.reporting.dto.HotelDto;
import com.hilton.reporting.dto.converters.HotelDtoConverter;
import com.hilton.reporting.exceptions.ResourceNotFoundException;
import com.hilton.reporting.repository.HotelRepository;
import com.hilton.reporting.service.HotelService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author 2814408
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class HotelServiceImpl implements HotelService {

	private final HotelRepository hotelRepository;

	private final HotelDtoConverter hotelDtoConverter;

	public List<HotelDto> getAllHotelDetails() {
		log.info("Retrieving all Hotel Details");
		try {
			List<Hotel> hotels = hotelRepository.findAll();
			log.debug("Found {} hotels", hotels.size());
			return hotels.stream().map(hotelDtoConverter::convertDomainEntityToDto).toList();
		} catch (Exception e) {
			log.error("Error retrieving hotels: ", e.getMessage(), e);
			throw e;
		}
	}

	public HotelDto getHotelByHotelCode(String hotelCode) {
		log.info("Retrieving the Hotel Details by hotel code");
		try {
			Hotel hotel = hotelRepository.findById(hotelCode).orElseThrow(() -> {
				log.error("Hotel not found with hotelCode: {}", hotelCode);
				return new ResourceNotFoundException("Hotel not found with code: " + hotelCode);
			});

			log.debug("Found booking: {}", hotel);
			return hotelDtoConverter.convertDomainEntityToDto(hotel);
		} catch (Exception e) {
			log.error("Error retrieving hotels: ", e.getMessage(), e);
			throw e;
		}
	}

}
