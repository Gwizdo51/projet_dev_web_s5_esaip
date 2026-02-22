package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.model.Review;
import fr.gwizdo.springBootDemo.demo.model.User;
import fr.gwizdo.springBootDemo.demo.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ReviewGraphQLController {

    private final RecipeService recipeService;

    @Autowired
    public ReviewGraphQLController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @QueryMapping
    public Review review(@Argument Long id) {
        return this.recipeService.getReviewById(id);
    }

    @SchemaMapping
    public Recipe recipe(Review review) {
        return this.recipeService.getReviewRecipe(review);
    }

    @SchemaMapping
    public User author(Review review) {
        return this.recipeService.getReviewAuthor(review);
    }

}
