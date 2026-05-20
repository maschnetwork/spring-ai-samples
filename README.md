# Spring AI Samples

A multi-module Maven project containing sample applications built with [Spring AI](https://docs.spring.io/spring-ai/reference/).

## Prerequisites

- Java 25
- Maven 3.9+ (or use the included Maven Wrapper)

## Project Structure

```
spring-ai-samples/
├── pom.xml                 # Parent POM (packaging: pom)
└── mcp-code-mode/          # MCP Client sample application
```

### Modules

| Module | Description |
|--------|-------------|
| `mcp-code-mode` | A Spring AI MCP (Model Context Protocol) Client sample application using `spring-ai-starter-mcp-client` |

## Building the Project

Using the Maven Wrapper:

```bash
./mvnw clean install
```

Or with a locally installed Maven:

```bash
mvn clean install
```

## Modules

### mcp-code-mode

A sample application demonstrating the use of Spring AI's MCP (Model Context Protocol) Client. This module uses `spring-boot-starter` and `spring-ai-starter-mcp-client` to showcase how to integrate MCP capabilities into a Spring Boot application.

- **Package**: `com.maschnetwork.mcpcodemode`
- **Main class**: `McpCodeModeApplication`

## License

This project is licensed under the MIT License. Copyright 2025 Maximilian Schellhorn. See the [LICENSE](LICENSE) file for details.
