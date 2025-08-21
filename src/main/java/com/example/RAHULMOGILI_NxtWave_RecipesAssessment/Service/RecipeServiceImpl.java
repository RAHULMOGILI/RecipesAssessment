package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Service;

import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model.Recipe;
import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Repo.RecipeRepo;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.*;

@Service
public class RecipeServiceImpl  {

    @Autowired
    private RecipeRepo recipeRepo;

    private List<Recipe> recipes = new ArrayList<>();

    @PostConstruct
    private void loadRecipes() {
        try {
            if (recipeRepo.count() >= 0) {
                ObjectMapper mapper = new ObjectMapper()
                        .configure(JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS.mappedFeature(), true)
                        .configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true);
                InputStream inputStream = getClass().getResourceAsStream("/recipes.json");

                // Read JSON as a Map<String, Recipe>
                Map<String, Recipe> recipeMap = mapper.readValue(
                        inputStream,
                        new TypeReference<Map<String, Recipe>>() {}
                );

                // Convert Map values to a List
                recipes.forEach(r -> {
                    if (Double.isNaN(r.getRating())) r.setRating(null);
                    if (r.getPrepTime() < 0) r.setPrepTime(null);
                    if (r.getCookTime() < 0) r.setCookTime(null);
                    if (r.getTotalTime() < 0) r.setTotalTime(null);
                });
                recipes = new ArrayList<>(recipeMap.values());

                // Save only once
                recipeRepo.saveAll(recipes);

                System.out.println("✅ Saved " + recipes.size() + " recipes into DB!");
            } else {
                // Load existing recipes into memory
                recipes = recipeRepo.findAll();
                System.out.println("⚡ Recipes already exist in DB, skipping JSON insert");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Recipe> getAllRecipes() {
        return recipes;
    }


    public Optional<Recipe> getRecipeByTitle(String title) {
        return recipes.stream()
                .filter(r -> r.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }


    public List<Recipe> getRecipesByCuisine(String cuisine) {
        return recipes.stream()
                .filter(r -> r.getCuisine().equalsIgnoreCase(cuisine))
                .toList();
    }
}
