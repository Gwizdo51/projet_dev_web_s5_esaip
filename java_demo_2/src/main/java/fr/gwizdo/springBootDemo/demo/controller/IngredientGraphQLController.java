package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.model.Ingredient;
import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@RestController
//@RequestMapping("/api/ingredient")
//public class IngredientController {
//
//    // get the list of all the possible ingredients
//    @GetMapping("/")
//    public String getAllIngredient() {
//        return "All ingredients";
//    }
//
//    // get the list of all the ingredients that contain the specified string
//    @GetMapping("/{searchString}")
//    public String getAllIngredientsLikeString(@PathVariable String searchString) {
//        return String.format("All ingredients like \"%s\"", searchString);
//    }
//
//    //
//
//}

@Controller
public class IngredientGraphQLController {

    private final RecipeService recipeService;

    @Autowired
    public IngredientGraphQLController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @QueryMapping
    public List<Ingredient> ingredients() {
        return this.recipeService.getAllIngredients();
    }

    @QueryMapping
    public Ingredient ingredient(@Argument Long id) {
        return this.recipeService.getIngredientById(id);
    }

    @SchemaMapping
    public List<Recipe> recipes(Ingredient ingredient) {
        return this.recipeService.getIngredientRecipes(ingredient);
    }

}
