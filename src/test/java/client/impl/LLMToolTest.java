package client.impl;

import org.junit.jupiter.api.Test;
import tool.impl.CurrentTimeTool;
import tool.impl.RandomNumberTool;
import tool.impl.SystemInfoTool;
import tool.registry.LLMToolRegistry;
import tool.registry.LLMToolRegistryImpl;

class LLMToolTest {

    @Test
    void test(){
        LLMToolRegistry toolRegistry = new LLMToolRegistryImpl();
        toolRegistry.register(
                new CurrentTimeTool(),
                new RandomNumberTool(),
                new SystemInfoTool()
        );

        System.out.println(toolRegistry.getToolNameList());
        System.out.println(toolRegistry.getToolDescList());
        System.out.println(toolRegistry.getTool("CurrentTime").execute(new Object()));
        System.out.println(toolRegistry.getTool("RandomNumber").execute(new Object()));
        System.out.println(toolRegistry.getTool("SystemInfo").execute(new Object()));
    }
}