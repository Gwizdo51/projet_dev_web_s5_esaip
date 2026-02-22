# projet_dev_web_s5_esaip

Ce dépôt réunit les différentes parties du projet de développement web du 5ème semestre du bachelor numérique de l'ESAIP.

Ce qui fonctionne :
- La base de données MariaDB (via Docker) -> tout est fonctionnel
- Le backoffice Django (via Docker) -> tout est fonctionnel
- Le serveur Java pour l'API web (via IntelliJ) -> l'authentification via JWT est fonctionnelle (enregistrement + authentification)

Ce qui manque : les applications frontends - j'ai un début d'application React Native, mais rien qui ne vaille la peine d'être rendu.

# Exigences et prérequis

- Docker (Desktop ou Engine)
- L'IDE IntelliJ IDEA
- L'explorateur de base de données de votre choix (HeidiSQL, DBeaver, ...)

**Recommandation** : [Bruno](https://www.usebruno.com/) - pour tester les requêtes API

# Installation et test

- Dans un terminal, allez dans le dossier `./docker/servers`
- Téléchargez l'image de la base de données MariaDB : `docker compose pull --ignore-buildable`
- Construisez l'image du serveur Django : `docker compose build`
- Lancez le serveur de base de données : `docker compose up -d database`
- Exécutez le script de création de base de données (le fichier `db.mariadb.sql`) dans votre explorateur de base de donnée
- Lancez le serveur Django : `docker compose up -d django`
- Exécutez les migrations Django (nécessaire à son fonctionnement interne) : `docker compose exec django python manage.py migrate`
- Créez un super utilisateur pour accéder à l'interface admin : `docker compose exec django python manage.py createsuperuser`
- Accédez à l'interface Django admin : http://localhost:8000
    - Vous pouvez explorer les données (CRUD complet sur toutes les entités), et filtrer les résultats suivants des critères
- Lancez IntelliJ, et ouvrez le dossier `java_web_server` en tant que projet
- Lancez le serveur API
- Pour tester les requêtes :
    - Lancez Bruno et ouvrez le dossier `bruno_collection`
    - Testez la communication avec le serveur : `auth/test (GET)` (résponse fixe : `{"message": "test OK", "count": 4537}`)
    - Enregistrez un nouvel utilisateur : `auth/register (POST)`
    - Authentifiez l'utilisateur créé : `auth/sign in (POST)`
    - Copiez le token retourné et enregistrez le dans un header Authorization :
        - Cliquez sur `bruno_collection`
        - Cliquez sur l'onglet `Auth`
        - Sélectionnez l'option "Bearer token", collez votre token, et enregistrez
    - Récupérez votre profil grâce à votre token : `user/get current user (GET)`

Pour arrêter le serveur Docker, depuis un terminal : `docker compose down`
