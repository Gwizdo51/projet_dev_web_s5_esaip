package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.model.Step;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StepRepository extends JpaRepository<Step, Long> {
    List<Step> findStepsByRecipe(Recipe recipe);

    Step findStepById(Long id);
}
