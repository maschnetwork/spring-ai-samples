# Bedrock Chat Sample

A simple Spring AI sample application that integrates with Amazon Bedrock to provide a chat endpoint powered by Anthropic Claude.

## Prerequisites

- Java 25
- Maven
- An AWS account with access to Amazon Bedrock and the Anthropic Claude model enabled in your region

## AWS Credentials Configuration

AWS credentials must be available through one of the following methods:

1. **Environment variables:**
   ```bash
   export AWS_ACCESS_KEY_ID=your-access-key
   export AWS_SECRET_ACCESS_KEY=your-secret-key
   export AWS_SESSION_TOKEN=your-session-token  # if using temporary credentials
   ```

2. **AWS credentials file** (`~/.aws/credentials`):
   ```ini
   [default]
   aws_access_key_id = your-access-key
   aws_secret_access_key = your-secret-key
   ```

3. **IAM role** (when running on AWS infrastructure such as EC2 or ECS)

## Running the Application

```bash
mvn spring-boot:run -pl bedrock-chat
```

The application starts on port 8080 by default.

## Usage

Send a chat message via the `/chat` endpoint:

```bash
curl -X POST http://localhost:8080/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "What is Spring AI?"}'
```

If no message is provided (or the body is empty), it defaults to "Tell me a joke".

**Note:** The message is limited to 1000 characters to prevent excessive token usage.

## Configuration

The following properties can be customized in `src/main/resources/application.properties`:

| Property | Default | Description |
|----------|---------|-------------|
| `spring.ai.bedrock.aws.region` | `us-east-1` | AWS region for Bedrock |
| `spring.ai.bedrock.anthropic.chat.model` | `anthropic.claude-3-5-sonnet-20241022-v2:0` | The Bedrock model ID to use |
| `spring.ai.bedrock.anthropic.chat.enabled` | `true` | Enable/disable the Anthropic chat model |
