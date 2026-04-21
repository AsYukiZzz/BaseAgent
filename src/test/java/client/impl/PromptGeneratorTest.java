package client.impl;

import org.junit.jupiter.api.Test;
import prompt.PromptGenerator;
import prompt.PromptGeneratorImpl;
import tool.impl.CurrentTimeTool;
import tool.impl.RandomNumberTool;
import tool.impl.SystemInfoTool;
import tool.registry.LLMToolRegistry;
import tool.registry.LLMToolRegistryImpl;

public class PromptGeneratorTest {

    @Test
    void test(){
        LLMToolRegistry toolRegistry = new LLMToolRegistryImpl();
        toolRegistry.register(
                new CurrentTimeTool(),
                new RandomNumberTool(),
                new SystemInfoTool()
        );

        PromptGenerator promptGenerator = new PromptGeneratorImpl();
        String prompt = promptGenerator.generatePrompt(
                "告诉我现在的时间",
                toolRegistry.getToolDescList(),
                toolRegistry.getToolNameList(),
                null
        );

        System.out.println(prompt);
    }
}