package fr.gwizdo.springBootDemo.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "recipes_ingredient", schema = "recipes", uniqueConstraints = {
        @UniqueConstraint(name = "label", columnNames = {"label"})
})
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "label", nullable = false, length = 100)
    private String label;

    @Column(name = "image_url")
    private String imageUrl;

    @OneToMany(mappedBy = "ingredient")
    private Set<Compose> recipesComposes = new LinkedHashSet<>();

}
