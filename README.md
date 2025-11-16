## Create a new Spring Boot project using Spring Initializr:

[https://start.spring.io/#!type=maven-project&language=java&platformVersion=3.5.7&packaging=jar&configurationFileFormat=properties&jvmVersion=25&groupId=org.treatments.platform.u202121579&artifactId=pc24341u202121579&name=pc24341u202121579&description=Demo%20project%20for%20Spring%20Boot&packageName=org.treatments.platform.u202121579.pc24341u202121579&dependencies=data-jpa,validation,web,devtools,postgresql,lombok](https://start.spring.io/#!type=maven-project&language=java&platformVersion=3.5.7&packaging=jar&configurationFileFormat=properties&jvmVersion=25&groupId=org.treatments.platform.u202121579&artifactId=pc24341u202121579&name=pc24341u202121579&description=Demo%20project%20for%20Spring%20Boot&packageName=org.treatments.platform.u202121579.pc24341u202121579&dependencies=data-jpa,validation,web,devtools,postgresql,lombok)

## Configuration

### pom.xml

1. Set Java version to 25:
```xml
<properties>
    <java.version>25</java.version>
</properties>
```

2. Add the following dependencies:
```xml
<!-- Pluralize -->
<dependency>
    <groupId>io.github.encryptorcode</groupId>
    <artifactId>pluralize</artifactId>
    <version>1.0.0</version>
</dependency>

        <!-- Springdoc OpenAPI -->
<dependency>
<groupId>org.springdoc</groupId>
<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
<version>2.8.13</version>
</dependency>
```
3. Import the @EnableJpaAuditing annotation into your main class (the one with @SpringBootApplication).
```java
@SpringBootApplication
@EnableJpaAuditing
```


### application.properties
```properties
# Spring Application Name
spring.application.name=name-of-your-application

# Spring DataSource Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/database-name
spring.datasource.username=postgres
spring.datasource.password=password
spring.datasource.driver-class-name=org.postgresql.Driver

# Spring Data JPA Configuration
spring.jpa.database=postgresql
spring.jpa.show-sql=true

# Spring Data JPA Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.naming.physical-strategy=name-of-your-packages.shared.infrastructure.persistence.jpa.configuration.strategy.SnakeCaseWithPluralizedTablePhysicalNamingStrategy

server.port=8091
```

### Access Swagger UI documentation at:

[http://localhost:8091/swagger-ui/index.html](http://localhost:8091/swagger-ui/index.html)
