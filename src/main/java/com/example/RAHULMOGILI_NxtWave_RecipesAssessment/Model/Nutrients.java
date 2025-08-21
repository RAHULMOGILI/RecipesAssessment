package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.Embeddable;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(using = NutrientsDeserializer.class)
@Embeddable
public class Nutrients {
    private String calories;
    private String carbohydrateContent;
    private String cholesterolContent;
    private String fiberContent;
    private String proteinContent;
    private String saturatedFatContent;
    private String sodiumContent;
    private String sugarContent;
    private String fatContent;
    private String unsaturatedFatContent;
    private String serviceSize;
    private String servingSize;

    public Nutrients(){}

    public String getServingSize() {
        return servingSize;
    }

    public void setServingSize(String servingSize) {
        this.servingSize = servingSize;
    }

    public String getServiceSize() {
        return serviceSize;
    }

    public void setServiceSize(String serviceSize) {
        this.serviceSize = serviceSize;
    }

    // ✅ getters and setters
    public String getCalories() { return calories; }
    public void setCalories(String calories) { this.calories = calories; }

    public String getCarbohydrateContent() { return carbohydrateContent; }
    public void setCarbohydrateContent(String carbohydrateContent) { this.carbohydrateContent = carbohydrateContent; }

    public String getCholesterolContent() { return cholesterolContent; }
    public void setCholesterolContent(String cholesterolContent) { this.cholesterolContent = cholesterolContent; }

    public String getFiberContent() { return fiberContent; }
    public void setFiberContent(String fiberContent) { this.fiberContent = fiberContent; }

    public String getProteinContent() { return proteinContent; }
    public void setProteinContent(String proteinContent) { this.proteinContent = proteinContent; }

    public String getSaturatedFatContent() { return saturatedFatContent; }
    public void setSaturatedFatContent(String saturatedFatContent) { this.saturatedFatContent = saturatedFatContent; }

    public String getSodiumContent() { return sodiumContent; }
    public void setSodiumContent(String sodiumContent) { this.sodiumContent = sodiumContent; }

    public String getSugarContent() { return sugarContent; }
    public void setSugarContent(String sugarContent) { this.sugarContent = sugarContent; }

    public String getFatContent() { return fatContent; }
    public void setFatContent(String fatContent) { this.fatContent = fatContent; }

    public String getUnsaturatedFatContent() { return unsaturatedFatContent; }
    public void setUnsaturatedFatContent(String unsaturatedFatContent) { this.unsaturatedFatContent = unsaturatedFatContent; }
}
