package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.model.Review;
import fr.gwizdo.springBootDemo.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Review findReviewById(Long id);

    List<Review> findAllByUser(User user);

    List<Review> findAllByRecipe(Recipe recipe);
}
