FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

EXPOSE 8080

CMD ["sh", "-c", "echo 'Minecraft Chess Network: server files are not ready yet' && sleep infinity"]
