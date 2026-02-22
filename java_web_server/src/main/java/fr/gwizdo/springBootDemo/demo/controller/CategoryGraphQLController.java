package fr.gwizdo.springBootDemo.demo.controller;

//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
import fr.gwizdo.springBootDemo.demo.model.Category;
import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.graphql.data.method.annotation.QueryMapping;
//import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

//@RestController
//@RequestMapping("/api/category")
@Controller
public class CategoryGraphQLController {

    private final RecipeService recipeService;

    @Autowired
    public CategoryGraphQLController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @QueryMapping
    public Category category(@Argument Long id) {
        return this.recipeService.getCategoryById(id);
    }

    @QueryMapping
    public List<Category> categories() {
        return this.recipeService.getAllCategories();
    }

    @SchemaMapping
    public List<Recipe> recipes(Category category) {
        return this.recipeService.getAllCategoryRecipes(category);
    }

}
