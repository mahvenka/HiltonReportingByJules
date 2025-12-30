package com.hilton.reporting.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hilton.reporting.domain.Hotel;

/**
 * @author 2814408
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, String> {

}
