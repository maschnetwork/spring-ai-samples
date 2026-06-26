# Spring AI Samples

A collection of sample projects demonstrating [Spring AI](https://docs.spring.io/spring-ai/reference/) capabilities, built with Spring Boot 4.0.5 and Spring AI 2.0.0-M4.

## Modules

| Module | Description |
|--------|-------------|
| [mcp-code-mode](mcp-code-mode/) | Demonstrates the Model Context Protocol (MCP) client integration using Spring AI's MCP client starter |

## Prerequisites

- **Java 25** (e.g., [Amazon Corretto 25](https://docs.aws.amazon.com/corretto/latest/corretto-25-ug/what-is-corretto-25.html))
- **Maven 3.9+** (or use the Maven wrapper if provided)

## Project Structure

```
spring-ai-samples/
├── pom.xml                  # Parent POM (multi-module)
├── LICENSE                  # MIT License
├── README.md
└── mcp-code-mode/
    ├── pom.xml              # Module POM with Spring AI BOM
    └── src/
        └── main/
            ├── java/com/maschnetwork/mcpcodemode/
            │   └── McpCodeModeApplication.java
            └── resources/
                └── application.properties
```

## Building

Clone the repository and build all modules:

```bash
git clone https://github.com/maschnetwork/spring-ai-samples.git
cd spring-ai-samples
mvn clean install
```

To build a specific module:

```bash
mvn clean install -pl mcp-code-mode
```

> **Note:** This project uses the [Spring Milestones](https://repo.spring.io/milestone) repository for Spring AI milestone releases. The repository is configured in the parent POM, so no additional Maven settings are required.

## Running

Each module is a standalone Spring Boot application. To run a module:

```bash
cd mcp-code-mode
mvn spring-boot:run
```

## Modules Overview

### mcp-code-mode

This module demonstrates how to use Spring AI's MCP (Model Context Protocol) client starter to connect to MCP-compatible tool servers. It uses the `spring-ai-starter-mcp-client` dependency to enable MCP client functionality within a Spring Boot application.

Key dependencies:
- `spring-boot-starter` - Core Spring Boot support
- `spring-ai-starter-mcp-client` - Spring AI MCP client auto-configuration
- `spring-boot-starter-test` - Testing support

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

Copyright (c) 2025 Maximilian Schellhorn
