# Quarkus: A Comprehensive Summary

This document provides a summary of Quarkus, a modern, Kubernetes-native Java framework. We'll cover its history, key features, and a guide to creating your first application.

## 📚 Table of Contents

*   [What is Quarkus?](#-what-is-quarkus)
*   [A Brief History](#-a-brief-history)
*   [Why Use Quarkus? Key Features](#-why-use-quarkus-key-features)
*   [Getting Started](#-getting-started)
    *   [Prerequisites](#-prerequisites)
    *   [Bootstrapping the Project](#-bootstrapping-the-project)
    *   [Running in Development Mode](#-running-in-development-mode)
*   [A Deeper Dive: Code Examples](#-a-deeper-dive-code-examples)
    *   [The Generated REST Endpoint](#-the-generated-rest-endpoint)
    *   [Using Dependency Injection](#-using-dependency-injection)
*   [Testing Your Application](#-testing-your-application)
    *   [Continuous Testing](#-continuous-testing)
*   [Packaging and Running the Application](#-packaging-and-running-the-application)
*   [Core Concepts: Extensions](#-core-concepts-extensions)
*   [Useful Resources](#-useful-resources)

## 📜 What is Quarkus?

Quarkus is an open-source, full-stack, Kubernetes-native Java framework designed for GraalVM and OpenJDK HotSpot. Its primary goal is to make Java a leading platform for serverless, cloud, and containerized environments.

Dubbed **"Supersonic Subatomic Java,"** Quarkus offers:
*   **Supersonic:** Incredibly fast startup times.
*   **Subatomic:** A tiny memory footprint.
*   **Java:** A familiar and powerful ecosystem for developers.

It achieves this through a "compile-time boot" approach. Quarkus performs as much processing as possible during the build phase, resulting in a highly optimized application at runtime.

## ⏳ A Brief History

Quarkus was initiated and is primarily led by **Red Hat**. It was first released in 2019. The motivation behind its creation was to address the shortcomings of traditional Java frameworks in modern cloud-native architectures.

While frameworks like Spring and Jakarta EE are powerful, their reliance on runtime reflection and dynamic proxies can lead to slower startup times and higher memory usage, which is not ideal for microservices, containers, and serverless functions that need to scale up and down quickly. Quarkus was built from the ground up to solve these specific problems.

## ✨ Why Use Quarkus? Key Features

*   **Supersonic Startup & Low Memory Footprint:** By shifting work from runtime to build time, Quarkus applications start in tens of milliseconds and use a fraction of the memory compared to traditional frameworks. This is especially beneficial when compiling to a **native executable** using GraalVM.
*   **Developer Joy:** Quarkus focuses heavily on the developer experience with features like:
    *   **Live Coding:** Make a change in your code, refresh your browser, and see the changes instantly without restarting the application.
    *   **Dev UI:** A dashboard available in development mode to see installed extensions, configuration, endpoints, and more.
    *   **Unified Configuration:** A single `application.properties` file manages all configurations.
    *   **Developer Services:** Quarkus can automatically spin up databases, message brokers, and other services in containers for development and testing.
*   **Container First:** Quarkus is designed with containers (like Docker) and orchestration platforms (like Kubernetes) in mind. Its low resource usage and fast startup make it perfect for auto-scaling microservices.
*   **Reactive and Imperative:** Quarkus allows you to choose the programming model that best fits your needs. You can write traditional, blocking **imperative** code or non-blocking, **reactive** code within the same application.

## 🚀 Getting Started

### Prerequisites

To complete this guide, you need:
*   An IDE
*   JDK 17+ installed with `JAVA_HOME` configured appropriately
*   Apache Maven 3.9.16+
*   (Optional) The Quarkus CLI if you want to use it
*   (Optional) GraalVM installed to build native executables
*   (Optional) A container runtime like Docker or Podman

> **Verify your Maven and Java setup**
> If you have multiple JDKs installed, you can verify which one Maven is using by running `mvn --version`.

### Bootstrapping the Project

You have two primary ways to create a new Quarkus project.

**Option 1: Create with the Quarkus CLI (Recommended)**

```bash
quarkus create app org.acme:getting-started --extension='rest'
cd getting-started
```

**Option 2: Create with the Maven Plugin**

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.38.0:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=getting-started \
    -Dextensions='rest'
cd getting-started
```

Both commands will generate a new project with a Maven structure, a sample REST endpoint, unit tests, and Dockerfiles.

### Running in Development Mode

Now, run the application in Quarkus's live coding mode:

```bash
./mvnw quarkus:dev
```

You will see output like this, and your application will be available at `http://localhost:8080`.

```
__  ____  __  _____   ___  __ ____  ______
 --/ __ \/ / / / _ | / _ \/ //_/ / / / __/
 -/ /_/ / /_/ / __ |/ , _/ ,< / /_/ /\ \
---\___\_\____/_/ |_/_/|_/_/|_|\____/___/
INFO  [io.quarkus] (Quarkus Main Thread) getting-started 1.0.0-SNAPSHOT on JVM (powered by Quarkus) started in 0.968s. Listening on: http://localhost:8080
INFO  [io.quarkus] (Quarkus Main Thread) Profile dev activated. Live Coding activated.
```

## 🔬 A Deeper Dive: Code Examples

### The Generated REST Endpoint

The project creation command generated `src/main/java/org/acme/GreetingResource.java` with a simple REST endpoint:

```java
package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        return "Hello from Quarkus REST";
    }
}
```

You can test it by running: `curl http://localhost:8080/hello`.

### Using Dependency Injection

Quarkus uses ArC, its CDI-based dependency injection solution. Let's create a service and inject it.

1.  **Create the service bean** in `src/main/java/org/acme/GreetingService.java`:

    ```java
    package org.acme;

    import jakarta.enterprise.context.ApplicationScoped;

    @ApplicationScoped
    public class GreetingService {
        public String greeting(String name) {
            return "hello " + name;
        }
    }
    ```

2.  **Inject the service** into `GreetingResource` and add a new endpoint:

    ```java
    package org.acme;

    import jakarta.inject.Inject;
    import jakarta.ws.rs.GET;
    import jakarta.ws.rs.Path;
    import jakarta.ws.rs.Produces;
    import jakarta.ws.rs.core.MediaType;

    @Path("/hello")
    public class GreetingResource {

        @Inject
        GreetingService service;

        @GET
        @Produces(MediaType.TEXT_PLAIN)
        @Path("/greeting/{name}")
        public String greeting(String name) {
            return service.greeting(name);
        }

        @GET
        @Produces(MediaType.TEXT_PLAIN)
        public String hello() {
            return "Hello from Quarkus REST";
        }
    }
    ```

Because you are in dev mode, just save the files and test the new endpoint: `curl http://localhost:8080/hello/greeting/quarkus`. The change is applied instantly!

## ✅ Testing Your Application

The generated project includes support for JUnit 5 and RestAssured. The test file `src/test/java/org/acme/GreetingResourceTest.java` can be updated to test both endpoints:

```java
package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/hello")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));
    }

    @Test
    void testGreetingEndpoint() {
        String name = "quarkus";
        given()
          .pathParam("name", name)
          .when().get("/hello/greeting/{name}")
          .then()
            .statusCode(200)
            .body(is("hello " + name));
    }
}
```

You can run these tests with `./mvnw test`.

### Continuous Testing

While in dev mode (`./mvnw quarkus:dev`), you can press `r` in the terminal to enable continuous testing. Quarkus will automatically re-run affected tests every time you save a file, giving you instant feedback.

## 📦 Packaging and Running the Application

To build the application, run:

```bash
./mvnw package
```

This produces a `quarkus-app` directory containing the runnable JAR and its dependencies. You can run the application using:

```bash
java -jar target/quarkus-app/quarkus-run.jar
```

To build a **native executable** (requires GraalVM):

```bash
./mvnw package -Dnative
```

The native executable will be in the `target/` directory. You can run it directly (`./target/getting-started-1.0.0-SNAPSHOT-runner`) and see its incredibly fast startup time.

## 🧩 Core Concepts: Extensions

The power of Quarkus lies in its vast ecosystem of extensions. As highlighted in the provided image, Quarkus offers a rich set of extensions to integrate with various technologies, including:
*   **Eclipse Vert.x:** For building high-performance, reactive, and event-driven applications.
*   **Eclipse MicroProfile:** A collection of specifications that optimize Enterprise Java for microservices.
*   **Spring:** Offers compatibility with Spring annotations and programming models.
*   **Hibernate:** The widely used Object-Relational Mapping (ORM) framework for Java.
*   **RESTEasy:** A JAX-RS implementation for creating RESTful web services.
*   **Apache Camel:** An open-source integration framework.
*   **Kubernetes & OpenShift:** Deep integration for seamless deployment and management.
*   **Jaeger & Prometheus:** For distributed tracing and metrics monitoring.
*   **Apache Kafka:** A distributed streaming platform.
*   **Netty:** A high-performance, asynchronous network application framework.

## 🔗 Useful Resources

*   **Official Website:** quarkus.io
*   **Application Generator:** code.quarkus.io
*   **Guides & Documentation:** quarkus.io/guides/
*   **Quarkus GitHub:** github.com/quarkusio/quarkus
