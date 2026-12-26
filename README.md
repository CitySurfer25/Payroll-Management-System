# Payroll Management System

A hands-on Spring Boot learning project, built one instruction at a time to prepare for Spring Boot developer interviews.

## Use case

A Payroll Management API. HR manages departments and employees. The system calculates tax and monthly payslips. Roles (`ADMIN`, `HR`, `EMPLOYEE`) are secured with Spring Security and JSON Web Token (JWT) in the final steps.

## Versions

| Item | Value |
| --- | --- |
| Spring Boot | 4.2.1 |
| Java | 21 (OpenJDK 21.0.12.1); `java.version` in `pom.xml` is currently 17 |
| Build tool | Maven (wrapper `mvnw` uses Maven 3.10.2) |
| Group / Artifact | `com.cts` / `payroll-management-system` |
| Base package | `com.cts.payrollmanagementsystem` |
| Packaging | Jar |
| Server port | 8080 |

Dependencies: Spring Web, Spring Data JPA, Validation, Spring Boot Actuator, Lombok, Spring Boot DevTools, and H2 Database (runtime).

## Finished instructions

Instructions 19, 27 and 28 were skipped, so they are not listed.

1. Reload Maven projects
2. Check Maven home path setting
3. Run `./mvnw -version`
4. Switch IntelliJ to Bundled Maven and reload
5. Create the packages
6. Create `HelloController`
7. Add `application.properties` settings
8. Run the application
9. Add the H2 dependency (fixes the DataSource startup error)
10. Test `/api/hello` and `/actuator/health`
11. Add `/api/hello/{name}` with `@PathVariable`
12. Create `GreetingService` with `@Service`
13. Constructor-inject the service into the controller
14. Try setter injection (`NullPointerException` without `@Autowired`)
15. Try field injection (warning, and `final` not possible)
16. Return to constructor injection with `private final`
17. Create `AppConfig` with a `@Bean` method for `Clock`
18. Inject `Clock` into the service, add `/api/time`
20. Create the `TaxCalculator` interface
21. Create `IndiaTaxCalculator` and `UsTaxCalculator`
22. Inject the interface into `PayrollService`, add `PayrollController`, read `NoUniqueBeanDefinitionException`
23. Fix with `@Primary`
24. Fix with `@Qualifier`
25. Inject a `Map<String, TaxCalculator>` and choose by country code
26. Create a circular dependency (`SalaryService`, `BonusService`), fix with `@Lazy`, then delete both classes
29. `@PostConstruct` and `@PreDestroy` with `TaxSlabLoader`
30. `BeanPostProcessor` with `BeanLifecycleLogger`
