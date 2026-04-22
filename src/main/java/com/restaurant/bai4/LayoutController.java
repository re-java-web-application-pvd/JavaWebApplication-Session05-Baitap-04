package com.restaurant.bai4;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LayoutController {

    @GetMapping("/bai4/dishes")
    public String showDishList() {
        return "bai4/dish-list";
    }

    @GetMapping("/bai4/dishes/1")
    public String showDishDetail() {
        return "bai4/dish-detail";
    }
}
