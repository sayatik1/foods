package com.example.springJPA.controller;

import com.example.springJPA.model.Food;
import com.example.springJPA.model.Manufacturer;
import com.example.springJPA.repository.FoodRepository;
import com.example.springJPA.repository.ManufacturerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FoodController {

    private final FoodRepository foodRepository;
    private final ManufacturerRepository manufacturerRepository;

    public FoodController(FoodRepository foodRepository,ManufacturerRepository manufacturerRepository){
        this.foodRepository = foodRepository;
        this.manufacturerRepository = manufacturerRepository;
    }

    @GetMapping("/add-food")
    public String addFoodPage(Model model){

        model.addAttribute("countries",manufacturerRepository.findAll());
        return "addFood";
    }

    @PostMapping("/add-food")
    public String addFood(@RequestParam(name = "foodName") String name,
                          @RequestParam(name = "foodCalories") int calories,
                          @RequestParam(name = "foodAmount") int amount,
                          @RequestParam(name = "foodPrice") int price,
                          @RequestParam(name = "countryId") Long id){

        Manufacturer manufacturer = manufacturerRepository.findById(id).orElseThrow();
        Food food = Food
                .builder()
                .name(name)
                .calories(calories)
                .amounts(amount)
                .price(price)
                .manufacturer(manufacturer)
                .build();

        foodRepository.save(food);

        return "redirect:/foods";

    }

    @GetMapping("/foods")
    public String getAll(Model model){
        model.addAttribute("foods",foodRepository.findAll());
        return "foods";
    }

    @GetMapping("/404")
    public String errorPage(){
        return "404";
    }

    @GetMapping("/edit-food/{id}")
    public String getById(@PathVariable(name = "id") Long id, Model model){

        model.addAttribute("countries",manufacturerRepository.findAll());

        Food food = foodRepository.findById(id).orElse(null);
        if(food != null){
            model.addAttribute("foodById",food);
            return "food";
        }else{
            return "redirect:/404";
        }
    }


    @PostMapping("/update-food")
    public String updateFood(@RequestParam(name = "foodId") Long id,
                             @RequestParam(name = "foodName") String name,
                             @RequestParam(name = "foodCalories") int calories,
                             @RequestParam(name = "foodAmounts") int amounts,
                             @RequestParam(name = "foodPrice") int price,
                             @RequestParam(name = "countryId") Long countryId){

        Manufacturer manufacturer = manufacturerRepository.findById(countryId).orElseThrow();
        Food food = foodRepository.findById(id).orElse(null);

        if(food != null){
            food = Food
                    .builder()
                    .id(id)
                    .name(name)
                    .calories(calories)
                    .amounts(amounts)
                    .price(price)
                    .manufacturer(manufacturer)
                    .build();

            foodRepository.save(food);

            return "redirect:/foods";
        }else {
            return "redirect:/404";
        }
    }

    @PostMapping("/delete-food")
    public String deleteFood(@RequestParam(name = "id") Long id){

        foodRepository.deleteById(id);

        return "redirect:/foods";
    }

}
