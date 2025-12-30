package com.hilton.reporting.dto.converters;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.hilton.reporting.domain.Hotel;
import com.hilton.reporting.dto.HotelDto;
import lombok.RequiredArgsConstructor;

/**
 * @author 2814408
 */
@Service("HotelDtoConverter")
@RequiredArgsConstructor
public class HotelDtoConverter implements EntityDtoConverter<Hotel, HotelDto> {

	private final ModelMapper modelMapper;

	@Override
	public HotelDto convertDomainEntityToDto(Hotel hotel) {
		HotelDto hotelDto = modelMapper.map(hotel, HotelDto.class);
		return hotelDto;
	}

	@Override
	public Hotel convertDtoToDomainEntity(HotelDto hotelDto) {
		Hotel hotel = modelMapper.map(hotelDto, Hotel.class);
		return hotel;
	}
}
