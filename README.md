# autoloc-devops

Projet Spring Boot **autoloc** (Java 17) avec un pipeline Jenkins CI/CD.

## Pipeline (`Jenkinsfile`)
1. **Checkout** : récupération du code depuis ce repository Git
2. **Build** : `mvn clean package -DskipTests`
3. **Tests** : `mvn test`
4. **Docker Build** : construction de l'image à partir du `Dockerfile`
5. **Docker Push** : publication de l'image sur Docker Hub (credential Jenkins `dockerhub`)
