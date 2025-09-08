# Stage 1: Build the application
FROM eclipse-temurin:20-jdk-jammy as builder

# Install Maven
# We'll download a specific version of Maven, unpack it, and add it to the PATH.
# Using a specific version ensures consistent builds.
ARG MAVEN_VERSION=3.9.5
ARG USER_HOME_DIR="/root"
# Corrected the BASE_URL to the Apache archive for Maven 3.9.5
ARG BASE_URL=https://archive.apache.org/dist/maven/maven-3/${MAVEN_VERSION}/binaries  <-- THIS LINE WAS CHANGED
ENV MAVEN_HOME /usr/share/maven
ENV MAVEN_CONFIG "$USER_HOME_DIR/.m2"
ENV PATH="${MAVEN_HOME}/bin:${PATH}"

RUN set -eux; \
    mkdir -p ${MAVEN_HOME} ${MAVEN_CONFIG}; \
    curl -fsSL ${BASE_URL}/apache-maven-${MAVEN_VERSION}-bin.tar.gz | tar -xz --strip-components=1 -C ${MAVEN_HOME}; \
    mvn -version

# Set the working directory inside the container
WORKDIR /app

# Copy the Maven project files (pom.xml) first to cache dependencies
COPY pom.xml .

# Download dependencies only if pom.xml changes
RUN mvn dependency:go-offline -B

# Copy the rest of the application source code
COPY src ./src

# Package the application into a JAR file
RUN mvn clean install -DskipTests

# Stage 2: Create the final lightweight runtime image
FROM eclipse-temurin:20-jre-jammy

# Set the working directory
WORKDIR /app

# Copy the built JAR file from the builder stage
COPY --from=builder /app/target/*.jar app.jar

# Expose the port your Spring Boot app runs on
EXPOSE 8080

# Run the application
CMD ["java", "-jar", "app.jar"]