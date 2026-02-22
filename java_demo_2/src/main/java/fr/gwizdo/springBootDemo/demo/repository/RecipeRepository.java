package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
//    List<Recipe> findRecipesByUser(User user);

    List<Recipe> findRecipesByUser(User user, Pageable pageable);

    List<Recipe> findRecipesByCategory(Category category);

    Recipe findByRecipesSteps(Set<Step> recipesSteps);

    Recipe findByRecipesComposes(Set<Compose> recipesComposes);

    Recipe findRecipeById(Long id);

    List<Recipe> findRecipesByUser(User user, Sort sort);

    Recipe findRecipeByRecipesReviews(Set<Review> recipesReviews);
}
