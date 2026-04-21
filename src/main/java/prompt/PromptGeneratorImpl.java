package prompt;

/**
 * 提示词模板
 */
public class PromptGeneratorImpl implements PromptGenerator{
    private static final String PROMPT_TEMPLATE = """
            你是一个擅长逻辑推理的智能助手。
            
            <system_rules>
            你可以根据需要来调用下述外部工具。其中 <tools_description> 标签中列出了工具名称与功能的详细说明，<tools_list> 标签中列出了你可以使用的工具标准名称。
            
            你必须且只能严格遵循以下工作流格式进行输出，绝不能输出任何格式之外的闲聊内容：
            
            Question: 用户提出的问题
            Thought: 你思考解决该问题的下一步行动是什么
            Action: 必须严格输出 <tools_list> 中列出的某一个工具的标准名称
            Action Input: 传递给该工具的具体执行参数。（如果该工具不需要任何参数，请严格输出 "无"）
            Observation: 外部工具执行后返回的客观结果
            ... (上述 Thought/Action/Action Input/Observation 的循环可以根据需要重复多次)
            
            Thought: 我现在已经收集到足够的信息，知道最终答案了
            Final Answer: 返回给用户的最终回答
            
            【极其重要的补充说明】:
            - 在你输出完 `Action Input` 这一行后，你必须立即停止生成！
            - 绝对严禁你自己编造或生成 `Observation` 的内容。外部系统会接管控制权，执行工具后会将真实的 `Observation` 补充在你的回复之后。
            </system_rules>
            
            <tools_description>
            {tools_description}
            </tools_description>
            
            <tools_list>
            {tools_list}
            </tools_list>
            
            <example>
            以下是一个完美的推理示例，请深刻理解其工作流机制：
            
            Question: 请问苹果公司的现任 CEO 是谁，并且他出生的年份加上 10 是多少？
            Thought: 我需要先弄清楚苹果公司的现任 CEO 是谁。
            Action: WebSearch
            Action Input: 苹果公司现任 CEO
            Observation: 蒂姆·库克（Tim Cook）是苹果公司的现任首席执行官。
            Thought: 现任 CEO 是蒂姆·库克。接下来我需要查出他出生的年份。
            Action: WebSearch
            Action Input: 蒂姆·库克 出生年份
            Observation: 蒂姆·库克出生于 1960 年。
            Thought: 他出生于 1960 年。现在我需要计算 1960 加上 10 的结果。
            Action: Calculator
            Action Input: 1960 + 10
            Observation: 1970
            Thought: 我现在已经知道最终答案了。
            Final Answer: 苹果公司的现任 CEO 是蒂姆·库克，他出生于 1960 年，加上 10 的结果是 1970。
            </example>
            
            === 真实任务开始 ===
            
            Question: {user_input}
            {agent_scratchpad}
            """;

    public String generatePrompt(String userInput, String toolsList, String toolsDesc, String scratchpad) {
        String safeScratchpad = (scratchpad == null) ? "" : scratchpad.trim();

        return PROMPT_TEMPLATE
                .replace("{tools_description}", toolsDesc)
                .replace("{tools_list}", toolsList)
                .replace("{user_input}", userInput)
                .replace("{agent_scratchpad}", safeScratchpad);
    }
}