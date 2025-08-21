# Recipes Assessment - Spring Boot

This project is developed as part of the **NxtWave Recipes Assessment**.  
It is a **Spring Boot application** that reads recipe data from a JSON source and persists it into a database.

---

## 🚀 Features
- Spring Boot backend using Java
- REST API for managing recipes
- Data model includes `Recipe` and `Nutrients`
- Uses Jackson for JSON parsing
- Configurable for relational database (PostgreSQL)

---

## ⚠️ Important Note About JSON Data

The JSON file provided for this assessment contains **invalid/inconsistent fields**:

- Some keys are misspelled (`serviceSize` vs `servingSize` and `Contient` vs `Continent`)  
- The file has **trailing or missing braces**, leading to:
