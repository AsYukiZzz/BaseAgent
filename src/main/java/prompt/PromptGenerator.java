package prompt;

/**
 * 提示词生成器模板
 */
public interface PromptGenerator {

    /**
     * 生成 Agent 首次运行的提示词
     */
    String generatePrompt(String userInput, String toolsList, String toolsDesc, String scratchpad);
}