package com.ete.restaurantlisting.mapper;

import com.ete.restaurantlisting.dto.RestaurantDTO;
import com.ete.restaurantlisting.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {

    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    RestaurantDTO mapRestaurantToRestaurantDTO(Restaurant restaurant);

    Restaurant mapRestaurantDTOToRestaurant(RestaurantDTO restaurantDTO);

}
