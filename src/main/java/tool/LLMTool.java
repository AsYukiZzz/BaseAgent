package tool;

/**
 * LLM 工具接口
 */
public interface LLMTool {

    /**
     * 获取工具名称
     */
    String getName();

    /**
     * 获取工具描述
     */
    String getDescription();

    /**
     * 执行工具
     */
    String execute(Object o);
}