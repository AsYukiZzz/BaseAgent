package tool.registry;

import tool.LLMTool;

import java.util.HashMap;
import java.util.stream.Collectors;

/**
 * LLM 工具注册实现类
 */
public class LLMToolRegistryImpl implements LLMToolRegistry {

    // 工具名称与实例映射表
    private final HashMap<String, LLMTool> map = new HashMap<>();

    /**
     * 注册工具
     */
    @Override
    public void register(LLMTool... tool) {
        for (LLMTool llmTool : tool) {
            map.put(llmTool.getName(), llmTool);
        }
    }

    /**
     * 通过工具名称获取工具实例
     */
    @Override
    public LLMTool getTool(String name) {
        if (name.isBlank()) {
            throw new RuntimeException("传入工具名称参数为不合法");
        }

        LLMTool llmTool = map.get(name);
        if (llmTool == null) {
            throw new RuntimeException("不存在传入的工具名称(name = " + name + ")对应的工具实例");
        }

        return llmTool;
    }

    /**
     * 获取工具名称列表
     */
    @Override
    public String getToolNameList() {
        return map.values().stream()
                .map(tool -> "- " + tool.getName() + "：" + tool.getDescription())
                .collect(Collectors.joining("\n"));
    }

    /**
     * 获取工具描述列表
     */
    @Override
    public String getToolDescList() {
        return "[" + String.join(", ", map.keySet()) + "]";
    }
}