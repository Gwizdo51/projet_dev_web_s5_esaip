package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.model.Review;
import fr.gwizdo.springBootDemo.demo.model.User;
import fr.gwizdo.springBootDemo.demo.service.RecipeService;
import fr.gwizdo.springBootDemo.demo.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

//@RestController
//@RequestMapping("/api/user")
@Controller
public class UserGraphQLController {

    private final UserService userService;
    private final RecipeService recipeService;

    private static final Logger logger = LoggerFactory.getLogger(UserGraphQLController.class);

    @Autowired
    public UserGraphQLController(
            UserService userService,
            RecipeService recipeService
    ) {
        this.userService = userService;
        this.recipeService = recipeService;
    }

    @QueryMapping
    public List<User> users(@Argument String nameContains) {
        UserGraphQLController.logger.info("users called, search string = '{}'", nameContains);
//        return this.userService.getAllUsers();
        return this.userService.searchUsersByName(nameContains);
    }

    @QueryMapping
    public Optional<User> user(@Argument Long id) {
        return this.userService.getUserById(id);
    }

    @SchemaMapping
    public List<Recipe> recipes(User user, @Argument Integer amount, @Argument Integer page) {
        UserGraphQLController.logger.info("recipes called, first {} recipes requested, page # {}", amount, page);
//        return this.recipeService.getAllUserRecipes(user);
        return this.recipeService.getUserRecipes(user, amount, page);
    }

    @BatchMapping
    public Map<User, Integer> recipeCount(List<User> users) {
        return this.recipeService.getUsersRecipeCount(users);
    }

    @SchemaMapping
    public List<Review> reviews(User user) {
        return this.recipeService.getUserReviews(user);
    }

}
