package com.restroapp.foodcatalogueMS.service;

import com.restroapp.foodcatalogueMS.dto.FoodCataloguePage;
import com.restroapp.foodcatalogueMS.dto.FoodItemDTO;
import com.restroapp.foodcatalogueMS.dto.Restaurant;
import com.restroapp.foodcatalogueMS.entity.FoodItem;
import com.restroapp.foodcatalogueMS.mapper.FoodItemMapper;
import com.restroapp.foodcatalogueMS.repo.FoodItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {

    @Autowired
    FoodItemRepo foodItemRepo;

    @Autowired
    private RestTemplate restTemplate;

    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {

        FoodItem foodItemSavedInDB = foodItemRepo.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO));
        return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(foodItemSavedInDB);
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId){
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        return createFoodCataloguePage(foodItemList, restaurant);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant){
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;

    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId){
        return restTemplate.getForObject("http://RESTAURANT-SERVICE/fetchById/"+restaurantId, Restaurant.class);
    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId){
        return foodItemRepo.findByRestaurantId(restaurantId);
    }
}

