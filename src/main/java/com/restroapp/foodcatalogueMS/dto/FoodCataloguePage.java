package com.restroapp.foodcatalogueMS.dto;

import com.restroapp.foodcatalogueMS.entity.FoodItem;
import jakarta.persistence.Column;

import java.util.List;

public class FoodCataloguePage {

    private List<FoodItem> foodItemList;
    private Restaurant restaurant;

    public void setFoodItemsList(List<FoodItem> foodItemList) {
    }

    public void setRestaurant(Restaurant restaurant) {

    }
}

