package fr.gwizdo.springBootDemo.demo.service;

import fr.gwizdo.springBootDemo.demo.dto.batchMapping.UserRecipeCountDto;
import fr.gwizdo.springBootDemo.demo.model.*;
import fr.gwizdo.springBootDemo.demo.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    private final CategoryRepository categoryRepository;
    private final StepRepository stepRepository;
    private final ComposeRepository composeRepository;
    private final IngredientRepository ingredientRepository;
    private final ReviewRepository reviewRepository;

    private static final Logger logger = LoggerFactory.getLogger(RecipeService.class);

    @Autowired
    public RecipeService(
            UserRepository userRepository,
            RecipeRepository recipeRepository,
            CategoryRepository categoryRepository,
            StepRepository stepRepository,
            ComposeRepository composeRepository,
            IngredientRepository ingredientRepository,
            ReviewRepository reviewRepository
    ) {
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.stepRepository = stepRepository;
        this.composeRepository = composeRepository;
        this.ingredientRepository = ingredientRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<Category> getAllCategories() {
        return this.categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return this.categoryRepository.findCategoryById(id);
    }

    public List<Recipe> getAllRecipes() {
        return this.recipeRepository.findAll();
    }

    public Recipe getRecipeById(Long id) {
        return this.recipeRepository.findRecipeById(id);
    }

    public List<Ingredient> getAllIngredients() {
        return this.ingredientRepository.findAll();
    }

    public Ingredient getIngredientById(Long id) {
        return this.ingredientRepository.findIngredientById(id);
    }

//    public List<Recipe> getAllUserRecipes(User user) {
//        return this.recipeRepository.findRecipesByUser(user);
//    }

    public Map<User, Integer> getUsersRecipeCount(List<User> users) {
        // 1. Extract the user IDs from the list of users.
        List<Long> userIds = users.stream()
                .map(User::getId)
                .toList();
        // 2. Call our efficient repository method to get all counts in ONE query.
        List<UserRecipeCountDto> counts = userRepository.countRecipesForUsers(userIds);
        // 3. Create a map of userId -> recipeCount for quick lookup.
        Map<Long, Long> countsMap = counts.stream()
                .collect(Collectors.toMap(
                        UserRecipeCountDto::userId,
                        UserRecipeCountDto::recipeCount
                ));
        // 4. Create the final map that Spring for GraphQL expects: Map<User, Integer>.
        // For each user in the original list, find their count in the map.
        // Use getOrDefault(user.getId(), 0L) to handle users with no recipes.
        return users.stream()
                .collect(Collectors.toMap(
                        user -> user, // Key is the original User object
                        // user -> countsMap.getOrDefault(user.getId(), 0L).intValue() // Value is the count
                        user -> countsMap.get(user.getId()).intValue() // Value is the count
                ));
    }

    public List<Recipe> getUserRecipes(User user, Integer amount, Integer page) {
        if (amount <= 0) {
            // return all the recipes of the user
            // return this.recipeRepository.findRecipesByUser(user);
            return this.recipeRepository.findRecipesByUser(user, Sort.by(Sort.Direction.ASC, "title"));
        }
        else {
            // https://www.baeldung.com/spring-data-jpa-pagination-sorting
            return this.recipeRepository.findRecipesByUser(user, PageRequest.of(page, amount).withSort(Sort.Direction.ASC, "title"));
        }
    }

    public User getRecipeAuthor(Recipe recipe) {
//        RecipeService.logger.info("getRecipeAuthor called");
//        RecipeService.logger.info(String.format("recipe id : %d", recipe.getId()));
        Set<Recipe> recipeSet = new LinkedHashSet<>();
        recipeSet.add(recipe);
//        User user = this.userRepository.findByRecipesRecipes(recipeSet);
//        RecipeService.logger.info(String.format("user id : %d", user.getId()));
//        return user;
        return this.userRepository.findByRecipesRecipes(recipeSet);
    }

    public Category getRecipeCategory(Recipe recipe) {
        Set<Recipe> recipeSet = new LinkedHashSet<>();
        recipeSet.add(recipe);
        return this.categoryRepository.findByRecipesRecipes(recipeSet);
    }

    public List<Recipe> getAllCategoryRecipes(Category category) {
        return this.recipeRepository.findRecipesByCategory(category);
    }

    public List<Step> getAllRecipeSteps(Recipe recipe) {
        return this.stepRepository.findStepsByRecipe(recipe);
    }

    public Recipe getStepRecipe(Step step) {
        Set<Step> stepSet = new LinkedHashSet<>();
        stepSet.add(step);
        return this.recipeRepository.findByRecipesSteps(stepSet);
    }

    public Step getStepById (Long id) {
        return this.stepRepository.findStepById(id);
    }

    public List<Ingredient> getRecipeIngredients(Recipe recipe) {
        List<Compose> ingredientReferences = this.composeRepository.findByRecipe(recipe);
        List<Ingredient> ingredients = new ArrayList<>();
        Set<Compose> tempSet = new LinkedHashSet<>();
        ingredientReferences.forEach(ingredientReference -> {
            tempSet.add(ingredientReference);
            ingredients.add(this.ingredientRepository.findByRecipesComposes(tempSet));
            tempSet.clear();
        });
        return ingredients;
    }

    public List<Recipe> getIngredientRecipes(Ingredient ingredient) {
        List<Compose> recipeReferences = this.composeRepository.findByIngredient(ingredient);
        List<Recipe> recipes = new ArrayList<>();
        Set<Compose> tempSet = new LinkedHashSet<>();
        recipeReferences.forEach(recipeReference -> {
            tempSet.add(recipeReference);
            recipes.add(this.recipeRepository.findByRecipesComposes(tempSet));
            tempSet.clear();
        });
        return recipes;
    }

    public Review getReviewById(Long id) {
        return this.reviewRepository.findReviewById(id);
    }

    public Recipe getReviewRecipe(Review review) {
        Set<Review> reviewSet = new LinkedHashSet<>();
        reviewSet.add(review);
        return this.recipeRepository.findRecipeByRecipesReviews(reviewSet);
    }

    public User getReviewAuthor(Review review) {
        Set<Review> reviewSet = new LinkedHashSet<>();
        reviewSet.add(review);
        return this.userRepository.findUserByRecipesReviews(reviewSet);
    }

    public List<Review> getUserReviews(User user) {
        return this.reviewRepository.findAllByUser(user);
    }

    public List<Review> getRecipeReviews(Recipe recipe) {
        return this.reviewRepository.findAllByRecipe(recipe);
    }

}
