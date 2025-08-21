package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Service;

import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model.Recipe;
import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Repo.RecipeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RecipeService {

    Page<Recipe> getAllRecipes(int page, int limit);

    List<Recipe> searchRecipes(String title, String cuisine, String calories,
                               String totalTime, String rating);
}
