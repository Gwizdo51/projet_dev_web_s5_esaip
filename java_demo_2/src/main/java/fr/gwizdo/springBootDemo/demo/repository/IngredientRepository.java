package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.Compose;
import fr.gwizdo.springBootDemo.demo.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Ingredient findByRecipesComposes(Set<Compose> recipesComposes);

    Ingredient findIngredientById(Long id);
}
