package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Controller;


import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model.Recipe;
import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Service.RecipeService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recipes")

public class RecipeController {


    private RecipeService recipeService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRecipes(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit){
        Page<Recipe> recipePage = recipeService.getAllRecipes(page, limit);

        Map<String, Object> response = new HashMap<>();
        response.put("page", page);
        response.put("limit", limit);
        response.put("total", recipePage.getTotalElements());
        response.put("data", recipePage.getContent());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public List<Recipe> searchRecipes(@RequestParam(required = false) String title,
                                        @RequestParam(required = false) String cuisine,
                                        @RequestParam(required = false) String calories,
                                        @RequestParam(required = false) String total_time,
                                        @RequestParam(required = false) String rating) {

        return recipeService.searchRecipes(title, cuisine, calories, total_time, rating);
    }
}
