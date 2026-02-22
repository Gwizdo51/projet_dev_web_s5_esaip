package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.Category;
import fr.gwizdo.springBootDemo.demo.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByRecipesRecipes(Set<Recipe> recipesRecipes);

    Category findCategoryById(Long id);
}
