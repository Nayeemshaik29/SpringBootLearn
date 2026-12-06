# Spring Boot Learn 🌱

<p align="center"><img src="docs/banner.svg" width="100%" alt="Spring Boot Learn banner"/></p>

> My Spring Boot learning projects, from first `@RestController` to JPA mappings and dynamic queries.

![Java](https://img.shields.io/badge/Java-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?logo=spring)
![H2](https://img.shields.io/badge/H2-database-blue)

## 📚 Modules

| Module | What it teaches |
|---|---|
| `Basic` | Project setup, beans, dependency injection |
| `introductionToSpringBoot` | Auto-configuration, properties, first REST endpoints |
| `springbootwebtutorial` | Web MVC, DTOs, validation, JPA mappings, dynamic queries |
| `homeworkapp` | Practice app combining controllers, services and a database |

## 🏗️ Typical module layout

```mermaid
flowchart LR
    C["Controller"] --> S["Service"] --> R["Repository<br/>Spring Data JPA"] --> DB[("H2 database")]
```

## 🚀 Run

```bash
cd introductionToSpringBoot && ./mvnw spring-boot:run
```

Theory: [SpringBootNotes](https://github.com/Nayeemshaik29/SpringBootNotes) · Production topics: [Production-Ready-Features-SpringBoot](https://github.com/Nayeemshaik29/Production-Ready-Features-SpringBoot)

---

<p align="center">Built by <a href="https://github.com/Nayeemshaik29"><b>Shaik Nayeem Basha</b></a> · <a href="https://nayeem-shaik.vercel.app">Portfolio</a></p>
