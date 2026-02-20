package com.backend.foodapp.controller;

import com.backend.foodapp.model.MenuItem;
import com.backend.foodapp.service.MenuItemService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @PostMapping("/restaurant/{restaurantId}")
    public MenuItem addMenuItem(
            @PathVariable Long restaurantId,
            @RequestBody MenuItem menuItem
    ) {
        return menuItemService.addMenuItemToRestaurant(restaurantId, menuItem);
    }
}
