# ---------- Etapa 1: compila el .jar con una imagen de Maven y JDK 21 ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -q package -DskipTests && cp target/*.jar app.jar

# ---------- Etapa 2: imagen final, solo eclipse-temurin:21-jre con el .jar copiado ----------
# Variante alpine de eclipse-temurin:21-jre: la variante Ubuntu supera los 300 MB permitidos
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Usuario sin privilegios: la aplicación no corre como root
RUN addgroup -S app && adduser -S -G app app

COPY --from=build /app/app.jar app.jar

ENV APP_ENV=production

EXPOSE 3001

USER app

ENTRYPOINT ["java", "-jar", "app.jar"]
