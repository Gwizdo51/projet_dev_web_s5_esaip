from django.db import models
# from django.contrib import admin
from django.utils.safestring import mark_safe
from datetime import datetime
# from django.utils.timezone import now


def base_image_tag(image_url):
    # return mark_safe(f'<img src="{self.image_url}" width="{size}" height="{size}" alt="image">')
    return mark_safe(f'<img src="{image_url}" alt="image">')
    # return mark_safe(f'<img src="{self.image_url}" alt="image" style="max-width: {max_size}px;max-height: {max_size}px;">')

class User(models.Model):
    name = models.CharField(max_length=50)
    email = models.EmailField(max_length=100, unique=True)
    password = models.CharField(max_length=255)
    image_url = models.URLField(max_length=255, blank=True, null=True)
    created_at = models.DateTimeField(default=datetime.now)
    updated_at = models.DateTimeField(default=datetime.now)
    deleted_at = models.DateTimeField(blank=True, null=True)
    # def image_tag_big(self):
    #     return base_image_tag(self, 250)
    # image_tag_big.short_description = "Image"
    # def image_tag_small(self):
    #     return base_image_tag(self, 100)
    # image_tag_small.short_description = "Image"
    def image_tag(self):
        return base_image_tag(self.image_url)
    image_tag.short_description = "Image"
    def __str__(self):
        return self.name

class Category(models.Model):
    label = models.CharField(max_length=50, unique=True)
    image_url = models.URLField(max_length=255, blank=True, null=True)
    def image_tag(self):
        return base_image_tag(self.image_url)
    image_tag.short_description = "Image"
    def __str__(self):
        return self.label

class Recipe(models.Model):
    title = models.CharField(max_length=100)
    description = models.TextField(blank=True)
    user = models.ForeignKey(User, on_delete=models.CASCADE)
    category = models.ForeignKey(Category, on_delete=models.CASCADE)
    image_url = models.URLField(max_length=255, blank=True, null=True)
    def image_tag(self):
        return base_image_tag(self.image_url)
    image_tag.short_description = "Image"
    def __str__(self):
        return self.title

class Ingredient(models.Model):
    label = models.CharField(max_length=100, unique=True)
    image_url = models.URLField(max_length=255, blank=True, null=True)
    def image_tag(self):
        return base_image_tag(self.image_url)
    image_tag.short_description = "Image"
    def __str__(self):
        return self.label

class Compose(models.Model):
    # composite primary key -> doesn't work with the admin site
    # pk = models.CompositePrimaryKey("recipe_id", "ingredient_id")
    recipe = models.ForeignKey(Recipe, on_delete=models.CASCADE)
    ingredient = models.ForeignKey(Ingredient, on_delete=models.CASCADE)
    quantity = models.CharField(max_length=50)
    class Meta:
        constraints = [
            models.UniqueConstraint(fields=["recipe_id", "ingredient_id"], name="unique_recipe_ingredient")
        ]
    def __str__(self):
        return f"{self.recipe.title}_{self.ingredient.label}"

class Step(models.Model):
    number = models.IntegerField()
    instructions = models.TextField()
    recipe = models.ForeignKey(Recipe, on_delete=models.CASCADE)
    def __str__(self):
        return str(self.number)

class Review(models.Model):
    stars = models.SmallIntegerField()
    message = models.TextField(blank=True)
    user = models.ForeignKey(User, on_delete=models.CASCADE)
    recipe = models.ForeignKey(Recipe, on_delete=models.CASCADE)
    # 1 review max per user per recipe
    class Meta:
        constraints = [
            models.UniqueConstraint(fields=["user_id", "recipe_id"], name="unique_review_per_user_recipe")
        ]
    def __str__(self):
        return f"{self.user.name} ({self.stars})"
