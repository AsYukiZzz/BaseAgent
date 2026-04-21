package tool.registry;

import tool.LLMTool;

/**
 * LLM 工具注册接口
 */
public interface LLMToolRegistry {

    /**
     * 注册工具
     */
    void register(LLMTool ...tool);

    /**
     * 通过工具名称获取工具实例
     */
    LLMTool getTool(String name);

    /**
     * 获取工具名称列表
     */
    String getToolNameList();

    /**
     * 获取工具描述列表
     */
    String getToolDescList();
}