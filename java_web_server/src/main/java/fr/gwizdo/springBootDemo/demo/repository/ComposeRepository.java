package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.Compose;
import fr.gwizdo.springBootDemo.demo.model.Ingredient;
import fr.gwizdo.springBootDemo.demo.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComposeRepository extends JpaRepository<Compose, Long> {
    List<Compose> findByRecipe(Recipe recipe);

    List<Compose> findByIngredient(Ingredient ingredient);
}
