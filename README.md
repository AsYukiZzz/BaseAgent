# BaseAgent

Java Agent 实现框架，支持 ReAct 和 CodeAct 两种模式（目前仅实现 ReAct）。

## 项目结构

```
src/main/java/
├── ReActExampleApplication.java     # 程序入口
├── agent/
│   ├── Agent.java                    # Agent 接口
│   └── ReActAgent.java               # ReAct 推理 Agent 实现
├── client/
│   ├── LLMClient.java                # LLM 客户端接口
│   └── OpenAILikeLLMClient.java     # OpenAI 兼容 API 客户端实现
├── parser/
│   ├── Parser.java                   # 解析器接口
│   ├── ParsedResult.java             # 解析结果
│   ├── ReActParseException.java      # 解析异常
│   └── impl/
│       └── ReActParser.java          # ReAct 格式解析器
├── prompt/
│   ├── PromptGenerator.java          # 提示词生成器接口
│   └── PromptGeneratorImpl.java      # 提示词生成器实现
├── properties/
│   └── OpenAILikeLLMProperties.java  # LLM 配置
└── tool/
    ├── LLMTool.java                  # 工具接口
    ├── impl/
    │   ├── CurrentTimeTool.java      # 获取当前时间工具
    │   ├── RandomNumberTool.java     # 随机数生成工具
    │   └── SystemInfoTool.java       # 系统信息工具
    └── registry/
        ├── LLMToolRegistry.java      # 工具注册表接口
        └── LLMToolRegistryImpl.java  # 工具注册表实现
```

## 核心组件

- **ReActAgent**: 实现 Agent 接口，执行 ReAct 推理循环 (最大 10 次迭代)
- **PlanAgent**: 基于规划执行的 Agent *(未实现)*
- **OpenAILikeLLMClient**: 支持 OpenAI 兼容 API 的 LLM 客户端
- **ReActParser**: 解析 LLM 返回的 ReAct 格式输出
- **LLMToolRegistry**: 管理可用工具的注册与查找

## 内置工具

| 工具 | 功能 |
|------|------|
| `CurrentTimeTool` | 获取当前时间 |
| `RandomNumberTool` | 生成随机数 |
| `SystemInfoTool` | 获取系统信息 |

## 配置

### 1. 环境变量 (`.env`)

API 密钥配置：

```env
OPENAI_API_KEY=your-api-key
```

### 2. 配置文件 (`src/main/resources/config.properties`)

```properties
llm.url=https://api.openai.com/v1
llm.model=gpt-4
```

## 运行

```bash
mvn compile exec:java -Dexec.mainClass="ReActExampleApplication"
```

## 技术栈

- Java 25
- Maven
- Gson (JSON 处理)
- Dotenv (环境变量)
- JUnit 5 (测试)