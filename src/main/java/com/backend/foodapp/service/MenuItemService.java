package com.backend.foodapp.service;

import com.backend.foodapp.model.MenuItem;
import com.backend.foodapp.model.Restaurant;
import com.backend.foodapp.repository.MenuItemRepository;
import com.backend.foodapp.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItemService(MenuItemRepository menuItemRepository,
                           RestaurantRepository restaurantRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public MenuItem addMenuItemToRestaurant(Long restaurantId, MenuItem menuItem) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        menuItem.setRestaurant(restaurant);
        return menuItemRepository.save(menuItem);
    }
}
