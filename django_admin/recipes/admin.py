from django.contrib import admin
from django.contrib.auth.models import User as AuthUser, Group as AuthGroup
from recipes.models import User, Category, Recipe, Ingredient, Compose, Step, Review
from django.contrib.auth.admin import UserAdmin as BaseUserAdmin
from django.contrib.auth.admin import GroupAdmin as BaseGroupAdmin
from django.core.validators import EMPTY_VALUES
from unfold.admin import ModelAdmin
from unfold.forms import AdminPasswordChangeForm, UserChangeForm, UserCreationForm
from unfold.contrib.filters.admin import TextFilter, FieldTextFilter, RelatedCheckboxFilter, SliderNumericFilter

# Unfold admin models
admin.site.unregister(AuthUser)
admin.site.unregister(AuthGroup)

@admin.register(AuthUser)
class UserAdmin(BaseUserAdmin, ModelAdmin):
    # Forms loaded from "unfold.forms"
    form = UserChangeForm
    add_form = UserCreationForm
    change_password_form = AdminPasswordChangeForm

@admin.register(AuthGroup)
class GroupAdmin(BaseGroupAdmin, ModelAdmin):
    pass


# Filters

class FilterByUser(TextFilter):
    title = "user name"
    # query parameter name in URL
    parameter_name = "user"
    def queryset(self, request, queryset):
        if self.value() not in EMPTY_VALUES:
            # __icontains
            return queryset.filter(user__name__icontains=self.value())
        return queryset

class FilterByIngredient(TextFilter):
    title = "ingredient label"
    # query parameter name in URL
    parameter_name = "ingredient"
    def queryset(self, request, queryset):
        if self.value() not in EMPTY_VALUES:
            # __icontains
            return queryset.filter(ingredient__label__icontains=self.value())
        return queryset

class FilterByRecipe(TextFilter):
    title = "recipe title"
    # query parameter name in URL
    parameter_name = "recipe"
    def queryset(self, request, queryset):
        if self.value() not in EMPTY_VALUES:
            return queryset.filter(recipe__title__icontains=self.value())
        return queryset


# Models

@admin.register(User)
class UserAdmin(ModelAdmin):
    list_display = ["name", "email", "created_at", "updated_at", "deleted_at", "image_tag"]
    ordering = ("name",)
    search_fields = ["name", "email"]
    list_filter = [
        ("name", FieldTextFilter),
        ("email", FieldTextFilter)
    ]
    list_filter_submit = True
    readonly_fields = ["image_tag"]

@admin.register(Category)
class CategoryAdmin(ModelAdmin):
    list_display = ["label", "image_tag"]
    ordering = ("label",)
    search_fields = ["label"]
    readonly_fields = ["image_tag"]

@admin.register(Recipe)
class RecipeAdmin(ModelAdmin):
    list_display = ["title", "description", "user", "category", "image_tag"]
    ordering = ("category",)
    search_fields = ["title", "user__name", "category__label"]
    list_filter = [
        ("title", FieldTextFilter),
        FilterByUser,
        ("category", RelatedCheckboxFilter)
    ]
    list_filter_submit = True
    readonly_fields = ["image_tag"]

@admin.register(Ingredient)
class IngredientAdmin(ModelAdmin):
    list_display = ["label", "image_tag"]
    ordering = ("label",)
    search_fields = ["label"]
    readonly_fields = ["image_tag"]

@admin.register(Compose)
class ComposeAdmin(ModelAdmin):
    list_display = ["recipe", "ingredient", "quantity"]
    ordering = ("recipe",)
    search_fields = ["recipe__title", "ingredient__label"]
    list_filter = [FilterByRecipe, FilterByIngredient]
    list_filter_submit = True

@admin.register(Step)
class StepAdmin(ModelAdmin):
    list_display = ["number", "instructions", "recipe"]
    ordering = ("recipe", "number")
    search_fields = ["recipe__title"]

@admin.register(Review)
class ReviewAdmin(ModelAdmin):
    list_display = ["user", "recipe", "stars", "message"]
    ordering = ("user",)
    search_fields = ["user__name", "recipe__title", "stars"]
    list_filter = [
        FilterByUser,
        FilterByRecipe,
        ("stars", SliderNumericFilter)
    ]
    list_filter_submit = True
