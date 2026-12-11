# Starting from eclipse-temurin:21-jdk-alpine official base image for java
FROM eclipse-temurin:21-jdk-alpine

# Expose the app port 8080
EXPOSE 8080

# Define the working directory
WORKDIR /usr/src/app

# Copy the java web app source file
COPY Main.java .

# Compile the source code
RUN javac Main.java

# Start the app
CMD ["java", "Main"]