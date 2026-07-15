# Spring AI Samples

A collection of sample projects demonstrating [Spring AI](https://docs.spring.io/spring-ai/reference/) capabilities.

Built with **Spring Boot 4.0.5**, **Spring AI 2.0.0-M4**, and **Java 25**.

## Modules

| Module | Description |
|--------|-------------|
| [mcp-code-mode](mcp-code-mode) | Spring AI MCP (Model Context Protocol) client sample |

## Prerequisites

- **Java 25** (Amazon Corretto recommended)
- **Maven 3.9+** (or use the Maven wrapper if provided)

## Build

```bash
mvn verify
```

This compiles all modules and runs tests.

## Run

Each module is a standalone Spring Boot application. To run a module:

```bash
cd mcp-code-mode
mvn spring-boot:run
```

## Project Structure

```
spring-ai-samples/
├── pom.xml                  # Parent POM (dependency management, module list)
├── mcp-code-mode/           # MCP client sample module
│   ├── pom.xml
│   └── src/
├── .github/workflows/       # CI configuration
└── LICENSE
```

## License

This project is licensed under the [MIT License](LICENSE).

Copyright (c) 2025 Maximilian Schellhorn
