package com.example.user_service.mapper;

import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    @Mapping(source = "userId", target = "id")
    @Mapping(target = "isActivate", expression = "java(user.isActivate())")
    UserResponseDto toResponseDto(User user);
}


