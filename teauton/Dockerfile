# ====== Stage 1: Build the app ======
FROM gradle:8.10-jdk17 AS builder
WORKDIR /app

# Copy toàn bộ project vào container
COPY . .

# Build app (chỉ lấy jar từ build/libs)
RUN gradle bootJar --no-daemon

# ====== Stage 2: Run the app ======
FROM eclipse-temurin:17-jdk AS runtime
WORKDIR /app

# Copy file jar từ stage 1
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose port
EXPOSE 8080

# Run Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]