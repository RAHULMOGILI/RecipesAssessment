package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Repo;

import com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeRepo extends JpaRepository<Recipe, Long> {

}
