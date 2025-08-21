package com.example.RAHULMOGILI_NxtWave_RecipesAssessment.Model;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class NutrientsDeserializer extends JsonDeserializer<Nutrients> {
    @Override
    public Nutrients deserialize(JsonParser p, DeserializationContext ctxt)
            throws IOException, JsonProcessingException {

        if (p.currentToken().isNumeric()) {
            // If "nutrients" is just a number → ignore and return empty Nutrients
            return new Nutrients();
        }

        ObjectMapper mapper = (ObjectMapper) p.getCodec();
        JsonNode node = mapper.readTree(p);

        Nutrients nutrients = new Nutrients();

        nutrients.setCalories(getValue(node, "calories"));
        nutrients.setCarbohydrateContent(getValue(node, "carbohydrateContent"));
        nutrients.setCholesterolContent(getValue(node, "cholesterolContent"));
        nutrients.setFiberContent(getValue(node, "fiberContent"));
        nutrients.setProteinContent(getValue(node, "proteinContent"));
        nutrients.setSaturatedFatContent(getValue(node, "saturatedFatContent"));
        nutrients.setSodiumContent(getValue(node, "sodiumContent"));
        nutrients.setSugarContent(getValue(node, "sugarContent"));
        nutrients.setFatContent(getValue(node, "fatContent"));
        nutrients.setUnsaturatedFatContent(getValue(node, "unsaturatedFatContent"));
        nutrients.setServiceSize(getValue(node, "serviceSize"));   // typo field
        nutrients.setServingSize(getValue(node, "servingSize"));   // correct field

        return nutrients;
    }
    private String getValue(JsonNode node, String field) {
        return node.has(field) ? node.get(field).asText() : null;
    }
}
