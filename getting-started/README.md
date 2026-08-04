# getting-started

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/getting-started-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## Related Guides

- REST ([guide](https://quarkus.io/guides/rest)): Build RESTful web services and APIs using Jakarta REST (formerly JAX-RS)

## Provided Code

### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)

### JAX-RS (Jakarta RESTful Web Services)

JAX-RS, now known as Jakarta RESTful Web Services, is a programming interface for creating RESTful web services in Java. It provides annotations and APIs to simplify the development of REST APIs. Quarkus implements this specification through `quarkus-rest`, which internally uses RESTEasy Reactive for high-performance, non-blocking RESTful services.

### Principal JAX-RS APIs

| API/Annotation   | Description                                                                 |
| :--------------- | :-------------------------------------------------------------------------- |
| `@Path`          | Defines the base URI path for a resource class or method.                   |
| `@GET`           | Indicates that the method responds to HTTP GET requests.                    |
| `@POST`          | Indicates that the method responds to HTTP POST requests.                   |
| `@PUT`           | Indicates that the method responds to HTTP PUT requests.                    |
| `@DELETE`        | Indicates that the method responds to HTTP DELETE requests.                 |
| `@Produces`      | Specifies the MIME media types that the resource can produce (e.g., `application/json`). |
| `@Consumes`      | Specifies the MIME media types that the resource can consume (e.g., `application/xml`). |
| `@PathParam`     | Binds the value of a URI path segment to a method parameter, field, or bean property. |
| `@QueryParam`    | Binds the value of a URI query parameter to a method parameter, field, or bean property. |
| `@HeaderParam`   | Binds the value of an HTTP header to a method parameter, field, or bean property. |
| `@FormParam`     | Binds the value of an HTML form parameter to a method parameter, field, or bean property. |
| `@Context`       | Injects an instance of a JAX-RS contextual type (e.g., `HttpServletRequest`). |


**Documentation:**
*   **Quarkus REST Documentation:** For practical guidance on building REST services with Quarkus, refer to the official Quarkus documentation by searching for "Quarkus REST" or "Quarkus writing REST services."
*   **Jakarta RESTful Web Services Specification:** To understand the underlying API and annotations, consult the official Jakarta EE documentation for the JAX-RS specification.

### CDI (Contexts and Dependency Injection)

Quarkus leverages **Quarkus Arc** (`quarkus-arc`) as its blazing-fast and efficient implementation of the Jakarta Contexts and Dependency Injection (CDI) specification. Arc is highly optimized for Quarkus's compile-time boot and native image generation, providing the dependency injection capabilities with minimal overhead.

CDI (Contexts and Dependency Injection) is a set of services that aims to integrate different components of a Java EE application. It provides dependency injection, which allows components to declare their dependencies rather than creating or looking them up.

### Principal CDI APIs

| API/Annotation   | Description                                                                 |
| :--------------- | :-------------------------------------------------------------------------- |
| `@Inject`        | Marks a dependency that should be injected by the CDI container.            |
| `@ApplicationScoped` | Specifies that a bean has a single instance for the entire application. |
| `@RequestScoped` | Specifies that a bean has a single instance per request.                     |
| `@Dependent`     | The default scope; a new instance is created whenever it is injected.       |
| `@Singleton`     | Specifies a single instance bean, similar to `@ApplicationScoped` but defined by JSR-330. |
| `@Produces`      | Marks a method or field as a producer of a CDI bean.                         |
| `@Disposes`      | Marks a method that observes and disposes of an object produced by a producer method. |
| `@Observer`       | Marks a method that observes events fired by the CDI event mechanism.      |
| `@Alternative`   | Specifies that a bean is an alternative, used for environment-specific implementations. |
| `@Stereotype`    | Defines a custom annotation that combines multiple annotations into one.   |
| `@Named`         | Provides a name for a bean, allowing it to be looked up by name.             |
| `@Qualifier`     | Custom annotation used to differentiate between multiple beans of the same type. |

### CDI vs. Spring: A Comparison

This table highlights key differences and similarities between CDI (as used in Quarkus) and Spring Framework's approach to dependency injection and component management.

| Feature                 | Quarkus (CDI)                                     | Spring Framework                                         |
| :---------------------- | :------------------------------------------------ | :------------------------------------------------------- |
| **Core Concept**        | Contexts and Dependency Injection (Jakarta EE spec) | Inversion of Control (IoC) Container, Dependency Injection |
| **Primary Annotations** | `@Inject`, `@ApplicationScoped`, `@RequestScoped`, `@Dependent`, `@Singleton`, `@Qualifier`, `@Produces` | `@Autowired`, `@Component`, `@Service`, `@Repository`, `@Controller`, `@Configuration`, `@Bean`, `@Qualifier` |
| **Scopes**              | `@ApplicationScoped`, `@RequestScoped`, `@Dependent`, `@Singleton` (JSR-330) | `@Scope("singleton")`, `@Scope("prototype")`, `@RequestScope`, `@SessionScope`, `@ApplicationScope`, `@WebServiceRequestScope` |
| **Bean Definition**     | Classes annotated with scope annotations or `@Dependent` are discovered. `@Produces` methods/fields. | Classes annotated with `@Component` (or stereotypes), `@Configuration` with `@Bean` methods. XML config also possible. |
| **Dependency Injection**| `@Inject`                                         | `@Autowired` (or constructor injection, setter injection) |
| **Qualifiers**          | `@Qualifier` annotation with custom annotations   | `@Qualifier` annotation with custom annotations or bean names |
| **Producers**           | `@Produces` methods or fields                     | `@Bean` methods in `@Configuration` classes              |
| **Interceptors/AOP**    | `@Interceptor` (CDI spec), using `beans.xml`      | Aspect-Oriented Programming (AOP) with `@Aspect`, `@Before`, `@Around`, `@After` |
| **Events**              | `@Observes`, `Event<T>`                           | Application Events (`ApplicationEvent`, `ApplicationListener`), `EventPublisher` |
| **Stereotypes**         | `@Stereotype` to group annotations                | Custom stereotype annotations (e.g., combining `@Component` and others) |
| **Runtime**             | Built for compile-time optimizations, native compilation (GraalVM) | Traditionally reflection-based, but AOT compilation is evolving |
| **Standard-driven**     | Part of Jakarta EE specifications (CDI, JAX-RS)   | De-facto industry standard, not spec-driven (though integrates with many specs) |

This table aims to provide a high-level overview for understanding both frameworks. For detailed information, refer to their respective official documentation.

### Quarkus Testing

Quarkus provides a powerful and efficient testing framework tightly integrated with JUnit 5, designed to support its fast boot times and native compilation capabilities. This allows for rapid feedback cycles during development and ensures that tests accurately reflect the production environment.

**Key Features and Modes:**

*   **Integration with JUnit 5:** Quarkus tests are standard JUnit 5 tests, allowing you to use all familiar JUnit annotations and assertions.
*   **`@QuarkusTest` Annotation:** This is the primary annotation for writing integration tests in Quarkus. When a test class is annotated with `@QuarkusTest`, Quarkus automatically starts its test environment, which includes the CDI container, configuration, and other Quarkus services. This means your tests run against a fully initialized Quarkus application context.
    *   **Test-Dev Mode (Continuous Testing):** Quarkus's testing framework supports "test-dev" mode (often referred to as Continuous Testing). This mode automatically re-runs affected tests whenever code changes, providing immediate feedback. You can activate it by running `./mvnw quarkus:test` and then pressing `r` for running all tests or `s` for stopping the watch.
    *   **Sub-modes for `QuarkusTest`:**
        *   **Standard Mode:** The default behavior where the entire application is started once for all tests in a test class.
        *   **`@QuarkusTestResource`:** Allows starting and stopping external resources (like databases or Kafka brokers) specifically for tests.
        *   **`@TestProfile`:** Enables running tests with different configurations or subsets of beans, useful for scenarios like testing against different environments or mock services.
        *   **`@QuarkusIntegrationTest`:** For running tests against a *packaged* application (JVM or native executable), ensuring the final artifact works as expected. This is typically slower than `@QuarkusTest` but provides higher confidence in the deployment.

**Unit Tests vs. Integration Tests and Mocking:**

Understanding the distinction between unit and integration tests is crucial for effective testing.

*   **Unit Tests:**
    *   **What they are:** Focus on testing individual, isolated components (units) of your code, such as a single method or class. They aim to verify the logic of the component in isolation, without external dependencies (like databases, external APIs, or even other complex application components).
    *   **When to use mocks:** Mocks, stubs, and fakes are extensively used in unit tests to simulate the behavior of these external dependencies. This ensures that the test only evaluates the logic of the "unit under test" and not the correctness or availability of its collaborators. For example, if a service depends on a repository, the repository would be mocked to return predefined data. Popular mocking frameworks include Mockito.
    *   **Quarkus Context:** Plain JUnit 5 tests, *without* the `@QuarkusTest` annotation.

*   **Integration Tests:**
    *   **What they are:** Verify that different components or services of an application work correctly together. They involve multiple parts of the system and often interact with real dependencies (e.g., a database, an actual REST endpoint). The goal is to ensure that the integrated system behaves as expected.
    *   **When to use mocks:** While integration tests aim for a more realistic environment, mocking can still be valuable for *external* services that are out of the application's control (e.g., a third-party API that is slow or unreliable). Within Quarkus integration tests (`@QuarkusTest`), you can replace specific CDI beans with mocks using `@InjectMock` (from `quarkus-junit5-mockito` extension) to isolate parts of your application while still running within a full Quarkus context.
    *   **Quarkus Context:** Tests typically annotated with `@QuarkusTest` or `@QuarkusIntegrationTest`, running within a Quarkus environment.

**How to Execute Tests:**

*   **Unit Tests:** Standard JUnit tests (not annotated with `@QuarkusTest`) can be executed using your IDE or `mvn test`.
*   **Integration Tests (`@QuarkusTest`):**
    *   **`./mvnw test`**: Runs all tests, including those annotated with `@QuarkusTest`.
    *   **`./mvnw quarkus:test`**: Starts Quarkus in continuous testing mode. Changes to your code or tests will automatically trigger a re-run of affected tests.
*   **Integration Tests (`@QuarkusIntegrationTest`):**
    *   **`./mvnw verify -Pnative -Dquarkus.test.native-image-profile=true`** (for native image tests)
    *   **`./mvnw verify`** (for JVM packaged application tests)

