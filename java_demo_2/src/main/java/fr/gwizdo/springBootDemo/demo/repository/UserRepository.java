package fr.gwizdo.springBootDemo.demo.repository;

import fr.gwizdo.springBootDemo.demo.dto.batchMapping.UserRecipeCountDto;
import fr.gwizdo.springBootDemo.demo.model.Recipe;
import fr.gwizdo.springBootDemo.demo.model.Review;
import fr.gwizdo.springBootDemo.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    User findByRecipesRecipes(Set<Recipe> recipesRecipes);

    Optional<User> findUserById(Long id);

    List<User> findByNameContainingIgnoreCase(String name);

    @Query("SELECT NEW fr.gwizdo.springBootDemo.demo.dto.batchMapping.UserRecipeCountDto(u.id, count(r)) FROM User u " +
           "LEFT JOIN u.recipesRecipes r " +
           "WHERE u.id IN :userIds " +
           "GROUP BY u.id")
    List<UserRecipeCountDto> countRecipesForUsers(@Param("userIds") List<Long> userIds);

    User findUserByRecipesReviews(Set<Review> recipesReviews);
}
