-- -------------- --
-- Table creation --
-- -------------- --

-- Create model Category
CREATE TABLE `recipes_category` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `label` varchar(50) NOT NULL UNIQUE,
    `image_url` varchar(255) NULL
) WITH SYSTEM VERSIONING;

-- Create model Ingredient
CREATE TABLE `recipes_ingredient` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `label` varchar(100) NOT NULL UNIQUE,
    `image_url` varchar(255) NULL
) WITH SYSTEM VERSIONING;

-- Create model User
CREATE TABLE `recipes_user` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `name` varchar(50) NOT NULL,
    `email` varchar(100) NOT NULL UNIQUE,
    `password` varchar(255) NOT NULL,
    `image_url` varchar(255) NULL,
    `created_at` datetime(6) NOT NULL DEFAULT NOW(),
    `updated_at` datetime(6) NOT NULL DEFAULT NOW(),
    `deleted_at` datetime(6) NULL
) WITH SYSTEM VERSIONING;

-- Create model Recipe
CREATE TABLE `recipes_recipe` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `title` varchar(100) NOT NULL,
    `description` longtext NOT NULL,
    `image_url` varchar(255) NULL,
    `category_id` bigint NOT NULL,
    `user_id` bigint NOT NULL
) WITH SYSTEM VERSIONING;

-- Create model Step
CREATE TABLE `recipes_step` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `number` integer NOT NULL,
    `instructions` longtext NOT NULL,
    `recipe_id` bigint NOT NULL
) WITH SYSTEM VERSIONING;

-- Create model Compose
CREATE TABLE `recipes_compose` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `quantity` varchar(50) NOT NULL,
    `ingredient_id` bigint NOT NULL,
    `recipe_id` bigint NOT NULL,
    CONSTRAINT `unique_recipe_ingredient` UNIQUE (`recipe_id`, `ingredient_id`)
) WITH SYSTEM VERSIONING;

-- Create model Review
CREATE TABLE `recipes_review` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `stars` smallint NOT NULL,
    `message` longtext NOT NULL,
    `recipe_id` bigint NOT NULL,
    `user_id` bigint NOT NULL,
    CONSTRAINT `unique_review_per_user_recipe` UNIQUE (`user_id`, `recipe_id`)
) WITH SYSTEM VERSIONING;

-- Create model Period
CREATE TABLE `recipes_period` (
    `id` bigint AUTO_INCREMENT NOT NULL PRIMARY KEY,
    `start` DATE NOT NULL,
    `end` DATE NOT NULL,
    `recipe_id` bigint NOT NULL,
    PERIOD FOR `date_period` (`start`, `end`)
) WITH SYSTEM VERSIONING;

-- ----------------------- --
-- Foreign key constraints --
-- ----------------------- --

ALTER TABLE `recipes_recipe` ADD CONSTRAINT `recipes_recipe_category_id_6d665355_fk_recipes_category_id`
    FOREIGN KEY (`category_id`) REFERENCES `recipes_category` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_recipe` ADD CONSTRAINT `recipes_recipe_user_id_c14b3239_fk_recipes_user_id`
    FOREIGN KEY (`user_id`) REFERENCES `recipes_user` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_step` ADD CONSTRAINT `recipes_step_recipe_id_6e9be28c_fk_recipes_recipe_id`
    FOREIGN KEY (`recipe_id`) REFERENCES `recipes_recipe` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_compose` ADD CONSTRAINT `recipes_compose_ingredient_id_87d92eed_fk_recipes_ingredient_id`
    FOREIGN KEY (`ingredient_id`) REFERENCES `recipes_ingredient` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_compose` ADD CONSTRAINT `recipes_compose_recipe_id_db6cb7bf_fk_recipes_recipe_id`
    FOREIGN KEY (`recipe_id`) REFERENCES `recipes_recipe` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_review` ADD CONSTRAINT `recipes_review_recipe_id_0edd9726_fk_recipes_recipe_id`
    FOREIGN KEY (`recipe_id`) REFERENCES `recipes_recipe` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_review` ADD CONSTRAINT `recipes_review_user_id_199f4d5d_fk_recipes_user_id`
    FOREIGN KEY (`user_id`) REFERENCES `recipes_user` (`id`) ON DELETE CASCADE;
ALTER TABLE `recipes_period` ADD CONSTRAINT `recipes_period_recipe_id_abcd1234_fk_recipes_recipe_id`
    FOREIGN KEY (`recipe_id`) REFERENCES `recipes_recipe` (`id`) ON DELETE CASCADE;

-- --------- --
-- Test data --
-- --------- --

-- users
INSERT INTO `recipes_user` (`id`, `name`, `email`, `password`, `image_url`) VALUES
(1, 'Alice', 'alice@example.com', 'azerty', 'https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcTpvRRub-ODLG5AAHLD4g1Hyx1X1RAbvUPuBpdM1whwQqdOOQiZzfSvuDtGrRgADTc-HMNwlumHxyAG4GFg7IKcs25oU0D2Qm9lWmwBpz0'),
(2, 'Bob', 'bob@example.com', 'azerty', 'https://encrypted-tbn1.gstatic.com/images?q=tbn:ANd9GcQi0PDfyyodLAdbPjWwlzDCl2cVsAJdXsOUZu_z1K6uVBYyJsXP0AdiIWAxnQGqzYM9eTDcc-JOlxILrdfj4GqfHEkwFwaO_m0bER0TRQ'),
(3, 'Charlie', 'charlie@example.com', 'azerty', 'https://i0.wp.com/www.smptheatre.co.uk/wp-content/uploads/2017/03/img-funny-parrot-getting-shot-couple-of-times-141.jpg?fit=1200%2C675&ssl=1');

-- categories
INSERT INTO `recipes_category` (`id`, `label`) VALUES
(1, 'Entrée'),
(2, 'Plat principal'),
(3, 'Dessert'),
(4, 'Boisson');

-- recipes
INSERT INTO `recipes_recipe` (`id`, `title`, `description`, `user_id`, `category_id`) VALUES
(1, 'Quiche Lorraine', 'Une tarte salée à base de lardons, œufs et crème.', 1, 2),
(2, 'Tarte aux pommes', 'Dessert classique avec pommes et cannelle.', 2, 3),
(3, 'Poulet rôti', 'Poulet cuit au four avec herbes et légumes.', 3, 2),
(4, 'Tiramisu', 'Dessert italien au café et mascarpone.', 1, 3),
(5, 'Pizza maison', 'Pizza avec sauce tomate, mozzarella et basilic.', 2, 2),
(6, 'Salade de riz', 'Riz froid avec légumes et thon.', 3, 1),
(7, 'Smoothie banane', 'Boisson fruitée à base de banane et yaourt.', 1, 4),
(8, 'Soupe de légumes', 'Entrée chaude avec légumes mixés.', 2, 1),
(9, 'Lasagnes', 'Plat italien avec viande, pâtes et béchamel.', 3, 2),
(10, 'Mousse au chocolat', 'Dessert aérien au chocolat noir.', 1, 3),
(11, 'Cake au citron', 'Gâteau moelleux parfumé au citron.', 2, 3),
(12, 'Omelette', 'Œufs battus cuits à la poêle.', 3, 1),
(13, 'Gratin dauphinois', 'Pommes de terre et crème gratinées.', 1, 2),
(14, 'Compote de pommes', 'Pommes cuites avec sucre et cannelle.', 2, 3),
(15, 'Thé glacé maison', 'Boisson fraîche au thé et citron.', 3, 4),
(16, 'Croque-monsieur', 'Sandwich chaud au jambon et fromage.', 1, 1),
(17, 'Spaghetti bolognaise', 'Pâtes avec sauce tomate et viande hachée.', 2, 2),
(18, 'Clafoutis aux cerises', 'Gâteau aux cerises et pâte à flan.', 3, 3),
(19, 'Velouté de champignons', 'Soupe crémeuse aux champignons.', 1, 1),
(20, 'Jus d’orange frais', 'Boisson pressée à base d’oranges.', 2, 4),
(21, 'Gâteau au yaourt', 'Dessert simple à base de yaourt.', 3, 3),
(22, 'Salade tomate mozzarella', 'Entrée fraîche avec tomates et mozzarella.', 1, 1);

-- ingredients
INSERT INTO `recipes_ingredient` (`id`, `label`) VALUES
(1, 'Œufs'),
(2, 'Farine'),
(3, 'Lait'),
(4, 'Beurre'),
(5, 'Sucre'),
(6, 'Sel'),
(7, 'Poivre'),
(8, 'Tomates'),
(9, 'Mozzarella'),
(10, 'Basilic'),
(11, 'Poulet'),
(12, 'Crème fraîche'),
(13, 'Champignons'),
(14, 'Oignons'),
(15, 'Ail'),
(16, 'Pâtes'),
(17, 'Riz'),
(18, 'Thon'),
(19, 'Citron'),
(20, 'Pommes'),
(21, 'Cannelle'),
(22, 'Chocolat'),
(23, 'Vanille'),
(24, 'Yaourt'),
(25, 'Miel'),
(26, 'Eau'),
(27, 'Jus d’orange'),
(28, 'Café'),
(29, 'Thé'),
(30, 'Menthe');

-- composes
INSERT INTO `recipes_compose` (`recipe_id`, `ingredient_id`, `quantity`) VALUES
(1, 4, '255 g'),
(1, 25, '1 unité(s)'),
(1, 13, '160 g'),
(1, 9, '229 g'),
(1, 19, '4 unité(s)'),
(2, 23, '300 g'),
(2, 21, '224 g'),
(2, 7, '4 unité(s)'),
(2, 8, '237 g'),
(2, 28, '52 g'),
(3, 1, '252 g'),
(3, 25, '4 unité(s)'),
(3, 27, '240 g'),
(3, 12, '184 ml'),
(3, 24, '1 unité(s)'),
(3, 17, '3 unité(s)'),
(4, 18, '4 unité(s)'),
(4, 7, '1 unité(s)'),
(4, 22, '173 g'),
(4, 13, '236 g'),
(4, 26, '125 g'),
(5, 14, '187 ml'),
(5, 26, '230 g'),
(5, 16, '251 g'),
(5, 12, '214 ml'),
(5, 2, '217 g'),
(6, 8, '267 g'),
(6, 3, '287 g'),
(6, 26, '145 g'),
(6, 20, '298 g'),
(6, 18, '1 unité(s)'),
(7, 9, '295 g'),
(7, 8, '149 g'),
(7, 24, '4 unité(s)'),
(7, 5, '168 ml'),
(8, 15, '1 unité(s)'),
(8, 9, '96 g'),
(8, 22, '106 g'),
(8, 23, '210 g'),
(8, 3, '217 g'),
(9, 28, '270 g'),
(9, 23, '290 g'),
(9, 15, '4 unité(s)'),
(9, 25, '3 unité(s)'),
(10, 17, '1 unité(s)'),
(10, 9, '75 g'),
(10, 7, '4 unité(s)'),
(10, 30, '110 ml'),
(11, 28, '150 g'),
(11, 4, '92 g'),
(11, 10, '188 g'),
(11, 26, '289 g'),
(11, 1, '167 g'),
(12, 10, '180 g'),
(12, 1, '270 g'),
(12, 28, '170 g'),
(12, 9, '130 g'),
(12, 4, '179 g'),
(12, 24, '1 unité(s)'),
(13, 28, '115 g'),
(13, 22, '277 g'),
(13, 18, '3 unité(s)'),
(13, 12, '181 ml'),
(13, 20, '300 g'),
(14, 17, '1 unité(s)'),
(14, 6, '3 unité(s)'),
(14, 13, '67 g'),
(14, 24, '3 unité(s)'),
(14, 23, '51 g'),
(15, 18, '2 unité(s)'),
(15, 4, '172 g'),
(15, 26, '94 g'),
(15, 7, '1 unité(s)'),
(15, 28, '190 g'),
(15, 15, '2 unité(s)'),
(16, 24, '4 unité(s)'),
(16, 17, '3 unité(s)'),
(16, 11, '228 g'),
(16, 25, '1 unité(s)'),
(17, 30, '136 ml'),
(17, 27, '83 g'),
(17, 8, '181 g'),
(17, 5, '155 ml'),
(17, 21, '205 g'),
(18, 14, '51 ml'),
(18, 28, '266 g'),
(18, 4, '75 g'),
(18, 29, '123 g'),
(18, 6, '2 unité(s)'),
(19, 24, '1 unité(s)'),
(19, 20, '227 g'),
(19, 7, '1 unité(s)'),
(19, 16, '282 g'),
(19, 21, '233 g'),
(19, 22, '259 g'),
(20, 14, '50 ml'),
(20, 6, '4 unité(s)'),
(20, 21, '139 g'),
(20, 23, '180 g'),
(20, 11, '134 g'),
(21, 5, '53 ml'),
(21, 19, '4 unité(s)'),
(21, 17, '1 unité(s)'),
(21, 15, '4 unité(s)'),
(22, 29, '107 g'),
(22, 3, '261 g'),
(22, 27, '116 g'),
(22, 18, '2 unité(s)');

-- steps
INSERT INTO `recipes_step` (`id`, `recipe_id`, `number`, `instructions`) VALUES
(1, 1, 1, 'Préchauffer le four à 180°C.'),
(2, 1, 2, 'Mélanger les œufs, la crème et les lardons.'),
(3, 1, 3, 'Verser sur la pâte et enfourner 35 minutes.'),
(4, 2, 1, 'Étaler la pâte dans un moule.'),
(5, 2, 2, 'Disposer les pommes tranchées et saupoudrer de cannelle.'),
(6, 2, 3, 'Cuire au four à 180°C pendant 40 minutes.'),
(7, 3, 1, 'Assaisonner le poulet avec sel, poivre et herbes.'),
(8, 3, 2, 'Placer dans un plat avec légumes.'),
(9, 3, 3, 'Cuire au four à 200°C pendant 1h15.'),
(10, 4, 1, 'Tremper les biscuits dans le café.'),
(11, 4, 2, 'Alterner couches de biscuits et crème mascarpone.'),
(12, 4, 3, 'Réfrigérer pendant 4 heures.'),
(13, 5, 1, 'Étaler la pâte à pizza.'),
(14, 5, 2, 'Ajouter sauce tomate, mozzarella et basilic.'),
(15, 5, 3, 'Cuire au four à 220°C pendant 15 minutes.'),
(16, 6, 1, 'Préparer les ingrédients.'),
(17, 6, 2, 'Suivre les instructions de cuisson.'),
(18, 6, 3, 'Servir chaud ou froid.'),
(19, 7, 1, 'Éplucher et couper les fruits.'),
(20, 7, 2, 'Mixer avec yaourt et miel.'),
(21, 7, 3, 'Servir frais.'),
(22, 8, 1, 'Éplucher et couper les légumes.'),
(23, 8, 2, 'Cuire dans l’eau bouillante 30 minutes.'),
(24, 8, 3, 'Mixer et assaisonner.'),
(25, 9, 1, 'Préparer la sauce bolognaise.'),
(26, 9, 2, 'Alterner couches de pâtes, sauce et béchamel.'),
(27, 9, 3, 'Cuire au four à 180°C pendant 45 minutes.'),
(28, 10, 1, 'Faire fondre le chocolat.'),
(29, 10, 2, 'Incorporer les blancs d’œufs montés en neige.'),
(30, 10, 3, 'Réfrigérer 3 heures.'),
(31, 11, 1, 'Mélanger les ingrédients dans un saladier.'),
(32, 11, 2, 'Verser dans un moule beurré.'),
(33, 11, 3, 'Cuire au four à 180°C pendant 40 minutes.'),
(34, 12, 1, 'Battre les œufs avec sel et poivre.'),
(35, 12, 2, 'Verser dans une poêle chaude.'),
(36, 12, 3, 'Cuire quelques minutes et plier.'),
(37, 13, 1, 'Éplucher et couper les pommes de terre.'),
(38, 13, 2, 'Disposer dans un plat avec crème et ail.'),
(39, 13, 3, 'Cuire au four à 180°C pendant 1 heure.'),
(40, 14, 1, 'Éplucher et couper les pommes.'),
(41, 14, 2, 'Cuire avec sucre et cannelle à feu doux.'),
(42, 14, 3, 'Mixer si désiré.'),
(43, 15, 1, 'Infuser le thé dans l’eau chaude.'),
(44, 15, 2, 'Ajouter sucre et citron.'),
(45, 15, 3, 'Laisser refroidir et servir avec glaçons.'),
(46, 16, 1, 'Assembler pain, jambon et fromage.'),
(47, 16, 2, 'Cuire à la poêle ou au four.'),
(48, 16, 3, 'Servir chaud.'),
(49, 17, 1, 'Cuire les pâtes dans l’eau bouillante.'),
(50, 17, 2, 'Préparer la sauce tomate avec viande.'),
(51, 17, 3, 'Mélanger et servir chaud.'),
(52, 18, 1, 'Disposer les cerises dans un plat beurré.'),
(53, 18, 2, 'Verser la pâte à flan par-dessus.'),
(54, 18, 3, 'Cuire au four à 180°C pendant 35 minutes.'),
(55, 19, 1, 'Éplucher et couper les légumes.'),
(56, 19, 2, 'Cuire dans l’eau bouillante 30 minutes.'),
(57, 19, 3, 'Mixer et assaisonner.'),
(58, 20, 1, 'Presser les oranges.'),
(59, 20, 2, 'Filtrer le jus si nécessaire.'),
(60, 20, 3, 'Servir frais.'),
(61, 21, 1, 'Mélanger tous les ingrédients.'),
(62, 21, 2, 'Verser dans un moule beurré.'),
(63, 21, 3, 'Cuire au four à 180°C pendant 35 minutes.'),
(64, 22, 1, 'Couper les tomates et la mozzarella.'),
(65, 22, 2, 'Assaisonner avec huile, sel et basilic.'),
(66, 22, 3, 'Servir frais.');

INSERT INTO `recipes_review` (`stars`, `message`, `user_id`, `recipe_id`) VALUES
(2, 'mid', 1, 2),
(5, 'ça tue sa mère', 3, 5),
(4, '', 2, 3),
(4, 'miam', 1, 14),
(1, 'beurk', 1, 21),
(2, 'j''ai adoré', 3, 10),
(3, '', 2, 13),
(4, 'olala', 3, 13),
(5, 'j''ai jamais rien mangé d''aussi bon', 1, 9),
(4, 'Ok +', 3, 22);

INSERT INTO `recipes_period` (`recipe_id`, `start`, `end`) VALUES
(22, '2001-06-01', '2001-08-31'),
(19, '2001-03-15', '2001-04-15'),
(19, '2001-09-15', '2001-11-07');

-- ----- --
-- Views --
-- ----- --

-- Créer une vue nommée Vue_Recette_Complete qui affiche :
--     Le titre de la recette
--     Sa description
--     Le nom de son auteur
--     Sa catégorie
--     Ses ingrédients et leurs quantités

-- delete view :
-- DROP VIEW IF EXISTS vue_recette_complete;

CREATE VIEW vue_recette_complete AS
SELECT r.title, r.description, c.label "category", u.name "author", i.label "ingredients", rc.quantity "quantity"
FROM recipes_recipe r
JOIN recipes_category c ON r.category_id = c.id
JOIN recipes_user u ON r.user_id = u.id
LEFT JOIN recipes_compose rc ON r.id = rc.recipe_id
LEFT JOIN recipes_ingredient i ON rc.ingredient_id = i.id
ORDER BY r.id;

-- -------- --
-- Triggers --
-- -------- --

-- delete trigger:
-- DROP TRIGGER IF EXISTS validate_recipe;

-- Avant insertion dans Recette : empêcher l’ajout d’une recette sans titre ou sans utilisateur
DELIMITER //
CREATE TRIGGER validate_recipe
BEFORE INSERT ON recipes_recipe FOR EACH ROW
BEGIN
	IF NEW.title = "" OR NEW.user_id = NULL THEN
		SIGNAL SQLSTATE "45000" SET MYSQL_ERRNO=1, MESSAGE_TEXT="Cannot insert a recipe with an empty title, or no associated author";
	END IF;
END //
DELIMITER ;

-- Après suppression dans Recette_Ingredient : supprimer les ingrédients orphelins (non utilisés dans aucune recette)
CREATE TRIGGER remove_orphan_ingredient_on_compose_delete
AFTER DELETE ON recipes_compose FOR EACH ROW
DELETE FROM recipes_ingredient i
WHERE i.id NOT IN (
    SELECT ingredient_id FROM recipes_compose
);

CREATE TRIGGER remove_orphan_ingredient_on_recipe_delete
AFTER DELETE ON recipes_recipe FOR EACH ROW
DELETE FROM recipes_ingredient i
WHERE i.id NOT IN (
    SELECT ingredient_id FROM recipes_compose
);

-- to test the trigger :

-- INSERT INTO recipes_recipe (title, description, user_id, category_id) VALUES
-- ('Soupe de lettres', 'miam', 1, 2);
-- INSERT INTO recipes_ingredient (label) VALUES
-- ('a'),
-- ('b'),
-- ('c');
-- INSERT INTO recipes_compose (recipe_id, ingredient_id, quantity) VALUES
-- (23, 31, '2 grammes'),
-- (23, 32, '3 litres'),
-- (23, 33, '6 unités');
-- DELETE FROM recipes_recipe r WHERE r.title = 'Soupe de lettres';

-- useless, can be done with a DEFAULT value (see table definition)
-- DELIMITER //
-- CREATE TRIGGER set_user_created_at
-- BEFORE INSERT ON recipes_user FOR EACH ROW
-- BEGIN
--     SET NEW.created_at = NOW();
-- END //
-- DELIMITER ;

DELIMITER //
CREATE TRIGGER set_user_updated_at
BEFORE UPDATE ON recipes_user FOR EACH ROW
BEGIN
    SET NEW.updated_at = NOW();
END //
DELIMITER ;
