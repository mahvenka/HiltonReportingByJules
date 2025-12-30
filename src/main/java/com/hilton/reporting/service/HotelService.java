package com.hilton.reporting.service;

import java.util.List;

import com.hilton.reporting.dto.HotelDto;

/**
 * @author 2814408
 */
public interface HotelService {

	public List<HotelDto> getAllHotelDetails();

	public HotelDto getHotelByHotelCode(String hotelCode);

}
