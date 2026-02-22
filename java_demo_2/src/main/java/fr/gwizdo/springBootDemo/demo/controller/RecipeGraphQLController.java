package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.model.*;
import fr.gwizdo.springBootDemo.demo.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@RestController
//@RequestMapping("/api/recipe")
@Controller
public class RecipeGraphQLController {

    private final RecipeService recipeService;

    @Autowired
    public RecipeGraphQLController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @QueryMapping
    public List<Recipe> recipes() {
        return this.recipeService.getAllRecipes();
    }

    @QueryMapping
    public Recipe recipe(@Argument Long id) {
        return this.recipeService.getRecipeById(id);
    }

    @SchemaMapping
    public User author(Recipe recipe) {
        return this.recipeService.getRecipeAuthor(recipe);
    }

    @SchemaMapping
    public Category category(Recipe recipe) {
        return this.recipeService.getRecipeCategory(recipe);
    }

    @QueryMapping
    public Step step(@Argument Long id) {
        return this.recipeService.getStepById(id);
    }

    @SchemaMapping
    public List<Step> steps(Recipe recipe) {
        return this.recipeService.getAllRecipeSteps(recipe);
    }

    @SchemaMapping
    public Recipe recipe(Step step) {
        return this.recipeService.getStepRecipe(step);
    }

    @SchemaMapping
    public List<Ingredient> ingredients(Recipe recipe) {
        return this.recipeService.getRecipeIngredients(recipe);
    }

    @SchemaMapping
    public List<Review> reviews(Recipe recipe) {
        return this.recipeService.getRecipeReviews(recipe);
    }

}
