<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-light.svg">
    <img src=".github/assets/banner-dark.svg" width="100%" alt="Spring Boot Learn: a dependency injection diagram, a Frosting interface with chocolate and strawberry implementations.">
  </picture>
</p>

Four small Spring Boot projects written while learning, in the order they were built.

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4_to_3.5-2A1536?logo=springboot&logoColor=E8FF6B)
![Java](https://img.shields.io/badge/Java-21_to_24-2A1536?logo=openjdk&logoColor=7FDBFF)
![H2](https://img.shields.io/badge/H2-database-2A1536?logoColor=7FDBFF)

| Module | Spring Boot | What it shows |
|---|---|---|
| `Basic` | 3.4.5 | Dependency injection with a cake example: `CakeBaker` needs a `Frosting` and a `Syrup`, with chocolate and strawberry versions of each; `@Primary` picks `ChocolateFrosting` |
| `introductionToSpringBoot` | 3.4.5 | Beans and configuration: `AppConfig`, a `DB` interface with `DevDB` and `ProdDB`, chosen by the `deploy.env` property with `@ConditionalOnProperty` |
| `springbootwebtutorial ` | 3.5.0 | A REST API for employees: `GET`, `POST`, `PUT`, `PATCH` and `DELETE` on `/employees`, ModelMapper DTOs, a custom role validator, a global response and error handler, H2 |
| `homeworkapp` | 3.5.0 | A department API on `/departments` with Spring Data JPA and H2, plus custom validators (`PrimeNumber`, `StrongPassword`) and a global exception handler |

The folder `springbootwebtutorial ` has a trailing space in its name.

## How the web modules are layered

```mermaid
flowchart LR
    C["Client"] --> CT["Controller"] --> S["Service"] --> R["Repository<br/>Spring Data JPA"] --> DB[("H2 file database")]
    CT -. errors .-> H["GlobalExceptionHandler"]
    V["Validators"] -.-> CT
```

## Run a module

```bash
cd introductionToSpringBoot
./mvnw spring-boot:run
```

Use the same command in any module folder. For the module with the trailing space, quote the name: `cd "springbootwebtutorial "`.

Related: [SpringBootNotes](https://github.com/Nayeemshaik29/SpringBootNotes) for the theory, and [Production-Ready-Features-SpringBoot](https://github.com/Nayeemshaik29/Production-Ready-Features-SpringBoot) for the next step.

## Author

**Shaik Nayeem Basha**, Associate Software Engineer.
[GitHub](https://github.com/Nayeemshaik29) · [LinkedIn](https://www.linkedin.com/in/nayeem-shaik29/)
