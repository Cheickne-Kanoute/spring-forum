# Spring Forum - Explication des modifications

## Ce qui a été corrigé

- Les dépendances Maven ont été remises sur des artefacts standards Spring Boot.
- Les repositories ont été nettoyés:
  - suppression d'une méthode invalide dans `UserRepository`
  - ajout de requêtes utiles pour le tri et la vérification des doublons
- Les services ont été durcis:
  - validation des champs vides
  - normalisation des valeurs avec `trim()`
  - recherche des utilisateurs et posts de manière cohérente
- Le contrôleur a été aligné avec les vues:
  - ajout d'une page `GET /login`
  - redirections plus propres vers la connexion
  - gestion des posts inexistants sans casser la page
- Les vues Thymeleaf ont été créées ou complétées:
  - `home.html`
  - `login.html`
  - `create-post.html`
  - `edit-post.html`
  - `post.html`

## Parcours utilisateur

1. L'utilisateur arrive sur l'accueil.
2. Il peut se connecter avec un pseudo simple.
3. Une fois connecté, il peut créer un post.
4. Depuis le détail d'un post, il peut le modifier ou le supprimer s'il en est l'auteur.

## Endpoints principaux

- `GET /` affiche les posts
- `GET /login` affiche le formulaire de connexion
- `POST /login` crée ou récupère l'utilisateur en session
- `GET /post/create` affiche le formulaire de création
- `POST /post/create` enregistre un post
- `GET /post/{id}` affiche un post
- `GET /post/edit/{id}` affiche l'édition
- `POST /post/update/{id}` met à jour un post
- `POST /post/delete/{id}` supprime un post

## Notes techniques

- Le style global est dans `src/main/resources/static/css/app.css`.
- Les dates sont affichées avec Thymeleaf via `#temporals.format(...)`.
- Le projet reste volontairement simple et monolithique, mais l'UI est maintenant plus moderne et mieux reliée au backend.
