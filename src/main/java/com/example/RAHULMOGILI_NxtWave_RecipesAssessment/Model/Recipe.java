package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "recipes")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }
    private Long id;

    private String Continent;       // Contient
    private String countryState;    // Country_State
    private String cuisine;

    private String title;
    private String url;

    private Double rating;


    public void setId(Long id) {
        this.id = id;
    }

    public String getContinent() {
        return Continent;
    }
    @JsonProperty("Contient")
    public void setContinent(String continent) {
        this.Continent = continent;
    }

    public String getCountryState() {
        return countryState;
    }

    @JsonProperty("Country_State")
    public void setCountryState(String countryState) {
        this.countryState = countryState;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    @Column(name = "title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }
    @JsonProperty("URL")
    public void setUrl(String url) {
        this.url = url;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Integer getTotalTime() {
        return totalTime;
    }

    @JsonProperty("total_time")
    public void setTotalTime(Integer totalTime) {
        this.totalTime = totalTime;
    }

    public Integer getPrepTime() {
        return prepTime;
    }

    @JsonProperty("prep_time")
    public void setPrepTime(Integer prepTime) {
        this.prepTime = prepTime;
    }

    public Integer getCookTime() {
        return cookTime;
    }

    @JsonProperty("cook_time")
    public void setCookTime(Integer cookTime) {
        this.cookTime = cookTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getInstructions() {
        return instructions;
    }

    public void setInstructions(List<String> instructions) {
        this.instructions = instructions;
    }


    public Nutrients getNutrients() {
        return nutrients;
    }

    public void setNutrients(Nutrients nutrients) {
        this.nutrients = nutrients;
    }

    public String getServes() {
        return serves;
    }

    public void setServes(String serves) {
        this.serves = serves;
    }

    private Integer totalTime;
    private Integer prepTime;
    private Integer cookTime;

    @Column(columnDefinition = "TEXT")
    private String description;

    // store arrays as JSON/CSV string

    @ElementCollection
    private List<String> ingredients;

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String>  ingredients) {
        this.ingredients = ingredients;
    }

    @ElementCollection
    private List<String> instructions;

    // nutrients can be saved as JSON string
    @Embedded
    private Nutrients nutrients;

    private String serves;

}
