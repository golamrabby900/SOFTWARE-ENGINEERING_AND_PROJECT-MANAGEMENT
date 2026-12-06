# SPRING BOOT COGNITIVE SKILLS ASSESSMENT

**GitHub Repository:**  
https://github.com/golamrabby900/SOFTWARE-ENGINEERING_AND_PROJECT-MANAGEMENT/tree/main/ASSIGNMENTS/Spring-Boot-Cognitive-Skills-Assessment

**Course:** Software Engineering and Project Management

**Topics:** Framework, JPA, Annotation, Dependency Injection, IoC, JDBC, REST API

**Total Questions:** 10

---

## Assignment Overview

This repository contains solutions to the Spring Boot Cognitive Skills Assessment.

The solutions include:

- Identification of coding errors.
- Explanation of each error.
- Corrected Java and Spring Boot code.
- Implementation of Spring Boot concepts and best practices.

---

# Q1. FRAMEWORK BASICS (MAIN CLASS)

## 1. Identified Errors

There are two main issues in the given code:

**Error 1: Missing `@SpringBootApplication` Annotation**

The main class does not have the `@SpringBootApplication` annotation. This annotation is required to enable Spring Boot's auto-configuration, component scanning, and configuration support.

**Error 2: Missing Import Statements**

The code does not include the required import statement for `SpringApplication`. Without the import, the compiler cannot recognize the class.

## 2. Explanation

The `@SpringBootApplication` annotation identifies the main configuration class of a Spring Boot application. It combines three important annotations:

- `@Configuration`
- `@EnableAutoConfiguration`
- `@ComponentScan`

Without this annotation, the application will not receive the normal Spring Boot configuration and component-scanning behavior.

The `SpringApplication` class must also be imported before it can be used.

Passing the `args` parameter to the `run()` method is recommended, although it is not mandatory.

## 3. Corrected Code

```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

## 4. Conclusion

The application requires the `@SpringBootApplication` annotation and the correct import statements to work as a Spring Boot application. Passing `args` to the `run()` method is also recommended.

---

# Q2. ANNOTATION: STEREOTYPES

## 1. Identified Errors

There are two main issues in the given code:

**Error 1: Incorrect Use of `@Repository` Annotation**

The `OrderService` class is annotated with `@Repository`, which is incorrect because it belongs to the service layer, not the data access layer.

**Error 2: Missing Spring Stereotype Annotation in `OrderRepository`**

The `OrderRepository` class does not have any Spring stereotype annotation. Therefore, Spring does not recognize it as a Spring-managed bean, and it cannot be injected into `OrderService`.

## 2. Explanation

Spring provides different stereotype annotations to identify different application layers.

- `@Component` identifies a general Spring-managed component.
- `@Service` identifies the service layer, which contains business logic.
- `@Repository` identifies the data access layer, which handles database operations.

In the given code, `@Repository` is incorrectly used on `OrderService`. Also, `OrderRepository` is not registered as a Spring bean because it lacks a stereotype annotation.

As a result, Spring cannot find an eligible bean for the `orderRepository` dependency. This causes an `UnsatisfiedDependencyException`, typically caused by a `NoSuchBeanDefinitionException`, during application startup.

## 3. Corrected Code

**OrderService.java**

```java
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
```

**OrderRepository.java**

```java
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {

    public List<Order> findAll() {
        return new ArrayList<>();
    }
}
```

## 4. Conclusion

The `@Service` annotation should be used for the service layer, while `@Repository` should be used for the data access layer. Adding the appropriate annotation allows Spring to register both classes as beans and perform dependency injection successfully.

---

# Q3. DEPENDENCY INJECTION

## 1. Identified Errors

There is one main issue in the given code:

**Error 1: Accessing an Autowired Dependency Inside the Constructor**

The `gateway` field is accessed inside the constructor before Spring performs field injection. Therefore, the `gateway` object is still `null` when `gateway.init()` is called.

This causes a `NullPointerException` at runtime.

## 2. Explanation

In field injection, Java first executes the constructor to create the object. After that, Spring injects the required dependencies into the fields.

Therefore, when the constructor calls `gateway.init()`, the `gateway` dependency has not yet been injected.

There are two ways to solve this problem:

- **Constructor Injection:** Inject the dependency through the constructor so that it is available when the constructor executes.
- **Lifecycle Callback:** Use the `@PostConstruct` annotation to execute the initialization method after dependency injection is completed.

## 3. Corrected Code

**Solution 1: Using Constructor Injection**

```java
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
        this.gateway.init();
    }
}
```

**Solution 2: Using `@PostConstruct`**

```java
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentGateway gateway;

    @PostConstruct
    public void initialize() {
        gateway.init();
    }
}
```

## 4. Conclusion

The problem occurs because field injection happens after constructor execution. Constructor injection or the `@PostConstruct` lifecycle callback ensures that the dependency is available before its initialization method is called.

---

# Q4. DEPENDENCY INJECTION: AMBIGUITY

## 1. Identified Errors

There is one main issue in the given code:

**Error 1: Multiple Beans of the Same Interface**

Both `EmailNotifier` and `SmsNotifier` implement the `Notifier` interface. However, `AlertService` requests a single `Notifier` dependency without specifying which implementation should be injected.

This creates ambiguity during dependency injection.

The exception thrown is:

`NoUniqueBeanDefinitionException`

## 2. Explanation

Spring detects both `EmailNotifier` and `SmsNotifier` as beans because they are annotated with `@Component`.

When Spring creates the `AlertService` bean, it finds two candidates for the `Notifier` dependency.

Since no specific implementation is selected, Spring cannot decide which bean to inject.

There are two ways to solve this problem:

- **@Primary:** Marks one bean as the default choice when multiple beans of the same type exist.
- **@Qualifier:** Specifies exactly which bean should be injected.

## 3. Corrected Code

**Solution 1: Using `@Primary`**

```java
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotifier implements Notifier {

    public void send(String msg) {
        // email
    }
}
```

Now Spring selects `EmailNotifier` as the default implementation.

**Solution 2: Using `@Qualifier`**

```java
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AlertService {

    private final Notifier notifier;

    public AlertService(
            @Qualifier("smsNotifier") Notifier notifier) {
        this.notifier = notifier;
    }
}
```

Here, `@Qualifier("smsNotifier")` tells Spring to inject the `SmsNotifier` bean.

## 4. Conclusion

The ambiguity occurs because multiple beans implement the same interface. Using `@Primary` or `@Qualifier` helps Spring identify the correct bean and resolve the dependency injection problem.

---

# Q5. IoC: BEAN CONFIGURATION

## 1. Identified Errors

There is one main design issue in the given code:

**Error 1: Manually Creating an Object Instead of Using the Spring Container**

The `ReportService` class creates a new `AppConfig` object using the `new` keyword and directly calls its `dataSource()` method.

This bypasses the Spring IoC container and violates the principle of Inversion of Control (IoC).

## 2. Explanation

In Spring, the IoC container is responsible for creating, configuring, and managing application objects (beans).

In the given code, `new AppConfig()` creates an object manually instead of allowing Spring to manage the configuration.

This can lead to several problems:

- Spring does not manage the manually created configuration object.
- The application may create additional `DataSource` instances.
- Dependency injection and container-managed lifecycle features may be bypassed.

The correct approach is to inject the Spring-managed `DataSource` bean into `ReportService` using constructor injection.

## 3. Corrected Code

**AppConfig.java**

```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/mydb");
        dataSource.setUsername("root");
        dataSource.setPassword("password");

        return dataSource;
    }
}
```

**ReportService.java**

```java
import org.springframework.stereotype.Service;
import javax.sql.DataSource;

@Service
public class ReportService {

    private final DataSource dataSource;

    public ReportService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void run() {
        // Use the injected DataSource
    }
}
```

## 4. Conclusion

The Spring IoC container should manage object creation and dependency injection. Using constructor injection instead of manually creating objects ensures that Spring manages the beans and their lifecycle properly.

---

# Q6. JPA: ENTITY MAPPING

## 1. Identified Errors

There are three main issues in the given code:

**Error 1: Missing `@Id` Annotation**

The `Student` entity does not have a field annotated with `@Id`. Every JPA entity must have a primary key to uniquely identify its records.

**Error 2: Missing Semicolon**

The declaration `private String email` does not end with a semicolon. This causes a Java compilation error.

**Error 3: Missing Import Statements**

The code does not include the required import statements for the `@Entity` and `@Column` annotations. These annotations must be imported from the Jakarta Persistence package.

## 2. Explanation

In JPA, the `@Entity` annotation identifies a Java class as a database entity.

Every entity must have a primary key, which is defined using the `@Id` annotation.

The `@GeneratedValue` annotation can be used to generate primary key values automatically, although it is not mandatory for every entity.

The `@Column` annotation specifies the mapping between a Java field and a database column.

Additionally, Java syntax requires a semicolon at the end of field declarations.

## 3. Corrected Code

```java
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    private Integer age;

    public Student() {
    }

    public Student(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Getters and Setters
}
```

## 4. Conclusion

A JPA entity must have a primary key defined with `@Id`. Correct imports and Java syntax are also necessary for successful compilation and proper entity mapping.

---

# Q7. JPA: REPOSITORY

## 1. Identified Errors

There are three main issues in the given code:

**Error 1: Incorrect Use of Class Instead of Interface**

The `JpaRepository` is an interface. Therefore, the repository should be declared using the `interface` keyword rather than `class`.

**Error 2: Missing Generic Type Parameter**

The `JpaRepository` interface requires two generic parameters:

- Entity type
- Primary key type

The given code provides only the entity type `Student` and does not specify the primary key type.

**Error 3: Missing Method Parameter**

The method `findByNameAndAge()` refers to two entity properties: `name` and `age`.

However, the method accepts only one parameter (`String name`). It must also include an age parameter.

## 2. Explanation

Spring Data JPA provides the `JpaRepository` interface to simplify database operations.

It automatically provides methods such as:

- `save()`
- `findById()`
- `findAll()`
- `deleteById()`

A repository must extend `JpaRepository<Entity, ID>`, where `Entity` represents the entity class and `ID` represents its primary key type.

Spring Data JPA also supports derived query methods. It generates queries based on method names.

For example, `findByNameAndAge()` requires both the name and age parameters.

The `Student` entity must also contain an `age` property for this derived query method to work.

## 3. Corrected Code

```java
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(String name, Integer age);
}
```

## 4. Conclusion

The repository must be declared as an interface extending `JpaRepository<Student, Long>`. The derived query method must also include parameters for both entity properties to work correctly.

---

# Q8. JDBC

## 1. Identified Errors

There are two major problems in the given code:

**Error 1: SQL Injection Vulnerability**

The user-provided `city` value is directly concatenated into the SQL query.

This makes the application vulnerable to SQL injection attacks because malicious input can modify the intended SQL statement.

**Error 2: Improper Resource Management**

The `Connection`, `Statement`, and `ResultSet` objects are not properly closed after use.

This can cause resource leaks and affect database performance.

## 2. Explanation

SQL injection occurs when user input is directly included in an SQL query without proper parameterization.

For example, an attacker may provide specially crafted input to change the meaning of the SQL statement.

To prevent this problem, JDBC provides `PreparedStatement`, which separates SQL commands from user input.

Another important practice is resource management.

Java's try-with-resources statement automatically closes resources after execution, even if an exception occurs.

Therefore, `PreparedStatement` and try-with-resources should be used together for safer JDBC operations.

## 3. Corrected Code

```java
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public List<String> getNames(String city) throws SQLException {

    List<String> names = new ArrayList<>();

    String sql = "SELECT name FROM users WHERE city = ?";

    try (
        Connection conn =
            DriverManager.getConnection(url, user, pass);

        PreparedStatement stmt =
            conn.prepareStatement(sql)
    ) {

        stmt.setString(1, city);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        }
    }

    return names;
}
```

## 4. Conclusion

Using `PreparedStatement` prevents SQL injection by safely handling user input. Try-with-resources automatically closes database resources and prevents resource leaks.

---

# Q9. REST API: CONTROLLER

## 1. Identified Errors

There are three main issues in the given code:

**Error 1: Incorrect Controller Annotation**

The class uses `@Controller` instead of `@RestController`.

A REST API should generally use `@RestController` to return data directly in the response body.

**Error 2: Missing `@PathVariable` Annotation**

The `getUser()` method receives an ID from the URL path, but the parameter is not annotated with `@PathVariable`.

Without this annotation, Spring does not explicitly bind the URL value to the method parameter.

**Error 3: Missing `@RequestBody` Annotation**

The `create()` method receives a `User` object from a JSON request body, but it does not use `@RequestBody`.

Therefore, Spring will not automatically deserialize the JSON request body into the `User` object as intended.

## 2. Explanation

In Spring MVC, `@Controller` is mainly used for handling web requests and returning views.

However, `@RestController` is designed for REST APIs. It combines `@Controller` and `@ResponseBody`, allowing Java objects to be converted into JSON or other response formats.

The `@PathVariable` annotation extracts values from the URL path.

For example:

`GET /api/users/5`

Here, the value `5` is extracted using `@PathVariable`.

The `@RequestBody` annotation converts the incoming JSON request body into a Java object.

For example, a POST request containing user information in JSON format can be converted into a `User` object using `@RequestBody`.

## 3. Corrected Code

```java
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.save(user);
    }
}
```

## 4. Conclusion

Using `@RestController`, `@PathVariable`, and `@RequestBody` ensures that GET and POST requests are handled correctly. These annotations allow Spring to map URL values and JSON request bodies to the appropriate Java method parameters.

---

# Q10. REST API: HTTP SEMANTICS AND ERROR HANDLING

## 1. Identified Errors

There are three main design and code problems in the given code:

**Error 1: Unsafe Optional Handling**

The `findById(id)` method returns an `Optional<Product>`, but the code directly calls `.get()`.

If the product does not exist, this can throw a `NoSuchElementException`.

**Error 2: Incorrect HTTP Method and URI Convention**

The delete operation uses `@PostMapping("/delete/{id}")`.

For RESTful API design, deleting a resource should use `@DeleteMapping` with the resource URI.

**Error 3: Improper HTTP Response Status Codes**

The delete method returns a simple string `"deleted"` without explicitly specifying an appropriate HTTP response status.

REST APIs should return suitable HTTP status codes to communicate the result of an operation.

For example:

- `200 OK`: The request was successful.
- `204 No Content`: The resource was successfully deleted without a response body.
- `404 Not Found`: The requested resource does not exist.

## 2. Explanation

The `findById()` method of Spring Data JPA returns an `Optional` object because the requested record may or may not exist.

Calling `.get()` without checking whether a value is present can cause an exception.

To handle this safely, we can use methods such as `map()` and `orElse()` to return an appropriate response.

RESTful APIs also follow standard HTTP methods:

- GET is used to retrieve resources.
- POST is used to create resources.
- PUT or PATCH is used to update resources.
- DELETE is used to delete resources.

The `ResponseEntity` class allows developers to control HTTP response status codes and response bodies.

## 3. Corrected Code

```java
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(
            @PathVariable Long id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
```

## 4. Conclusion

The application should handle `Optional` values safely, use `@DeleteMapping` for delete operations, and return appropriate HTTP status codes. Using `ResponseEntity` improves REST API error handling and communication with clients.

---

# FINAL SUMMARY

The assessment covers ten important Spring Boot concepts, including framework configuration, stereotype annotations, dependency injection, IoC, JPA, JDBC, and REST API design.

Each question identifies the errors in the given code, explains why those errors occur, and provides corrected code using appropriate Spring Boot practices.

**End of Assignment**
