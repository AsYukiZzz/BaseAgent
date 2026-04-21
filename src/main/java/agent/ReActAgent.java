package agent;

import client.LLMClient;
import client.OpenAILikeLLMClient;
import parser.ParsedResult;
import parser.Parser;
import parser.ReActParseException;
import parser.impl.ReActParser;
import prompt.PromptGenerator;
import prompt.PromptGeneratorImpl;
import properties.OpenAILikeLLMProperties;
import tool.LLMTool;
import tool.impl.CurrentTimeTool;
import tool.impl.RandomNumberTool;
import tool.impl.SystemInfoTool;
import tool.registry.LLMToolRegistry;
import tool.registry.LLMToolRegistryImpl;

public class ReActAgent implements Agent {
    private final OpenAILikeLLMProperties properties;
    private final LLMClient llmClient;
    private final LLMToolRegistry llmToolRegistry;
    private final PromptGenerator promptGenerator;
    private final Parser parser;
    private final int maxRetries;

    /**
     * Agent 初始化
     */
    public ReActAgent() {

        // 1. 初始化 LLM 配置
        properties = new OpenAILikeLLMProperties();

        // 2. 初始化 LLM 客户端实例
        llmClient = new OpenAILikeLLMClient(
                properties.getUrl(),
                properties.getModel(),
                properties.getKey()
        );

        // 3. 初始化 LLM 工具表实例
        llmToolRegistry = new LLMToolRegistryImpl();

        // 4. 注册 LLM 工具
        llmToolRegistry.register(
                new CurrentTimeTool(),
                new RandomNumberTool(),
                new SystemInfoTool()
        );

        // 5. 初始化提示词生成工具
        promptGenerator = new PromptGeneratorImpl();

        // 6. 初始化解析器
        parser = new ReActParser();

        // 5. 初始化最大迭代次数
        maxRetries = 10;
    }

    /**
     * Agent 核心执行逻辑
     */
    public String run(String userInput) {

        // 当前迭代次数
        int iteration = 0;

        // 上下文存储器
        StringBuilder scratchpad = new StringBuilder();

        // 工具执行结果
        String observationResult;

        while (iteration < maxRetries) {
            // 1. 更新迭代次数
            iteration++;

            // 2. 向 LLM 发送信息并获取回应
            String response = llmClient.requestLLM(promptGenerator.generatePrompt(
                    userInput,
                    llmToolRegistry.getToolNameList(),
                    llmToolRegistry.getToolDescList(),
                    scratchpad.toString()
            ));
            System.out.println(response);

            // 3. 解析 LLM 的回应
            try {
                ParsedResult parsedResult = parser.parse(response);

                // 3.1.1 ReAct 推理结束，返回最终结果
                if (parsedResult.isFinish()) {
                    return parsedResult.getFinalAnswer();
                }

                // 3.2.1 ReAct 要求调用工具
                LLMTool tool = llmToolRegistry.getTool(parsedResult.getActionName());
                if (tool != null) {
                    observationResult = tool.execute(parsedResult.getActionInput());
                    System.out.println("工具调用结果：" + observationResult);
                } else {
                    observationResult = "找不到名为 [" + parsedResult.getActionName() + "] 的工具，请检查拼写是否与工具列表完全一致。";
                }
            } catch (ReActParseException e) {
                System.out.println("模型输出内容非法，将发回模型尝试自纠错");
                observationResult = e.getMessage();
            }

            scratchpad.append(response)
                    .append("\nObservation: ")
                    .append(observationResult)
                    .append("\n");
        }

        return null;
    }
}