package com.lms.project.mapper;

import org.mapstruct.Mapper;

import com.lms.project.dto.response.AddressResponse;
import com.lms.project.entity.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressResponse toResponse(Address address);

}
