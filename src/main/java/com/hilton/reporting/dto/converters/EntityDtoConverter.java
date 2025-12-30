package com.hilton.reporting.dto.converters;

/**
 * Generic interface for conversion of Domain Entity to Data Transfer Object and vice versa
 * @author 2814408
 * @param <DomainEntity> input domain entity object type
 * @param <Dto> input data transfer object type
 */
public interface EntityDtoConverter<DomainEntity, Dto> {

	/**
	 * Converts entity to dto.
	 * @param domainentity
	 * @return
	 */
	Dto convertDomainEntityToDto(DomainEntity domainEntity);

	/**
	 * Converts dto to entity.
	 * @param dto
	 * @return
	 */
	DomainEntity convertDtoToDomainEntity(Dto dto);

}
