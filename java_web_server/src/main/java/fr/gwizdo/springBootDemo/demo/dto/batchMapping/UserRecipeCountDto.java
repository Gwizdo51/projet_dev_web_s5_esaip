package fr.gwizdo.springBootDemo.demo.dto.batchMapping;

public record UserRecipeCountDto(
        Long userId,
        Long recipeCount
) {}
