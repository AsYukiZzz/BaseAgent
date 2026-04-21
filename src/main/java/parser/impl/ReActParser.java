package parser.impl;

import parser.ParsedResult;
import parser.Parser;
import parser.ReActParseException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ReAct 文本解析器
 */
public class ReActParser implements Parser {

    // 匹配调用工具的正则表达式
    private final Pattern ACTION_PATTERN = Pattern.compile(
            "Action:\\s*(.*?)\\s+Action Input:\\s*(.*)",
            Pattern.DOTALL
    );

    /**
     * 执行解析操作
     */
    public ParsedResult parse(String llmOutput) throws ReActParseException {
        if (llmOutput == null || llmOutput.trim().isEmpty()) {
            throw new ReActParseException("模型的输出的内容为空");
        }

        // 1. 检查是否为最终推理结果
        String FINAL_ANSWER_PREFIX = "Final Answer:";
        int finalAnswerIndex = llmOutput.indexOf(FINAL_ANSWER_PREFIX);
        if (finalAnswerIndex != -1) {
            String answerText = llmOutput.substring(finalAnswerIndex + FINAL_ANSWER_PREFIX.length()).trim();
            return ParsedResult.finishWithAnswer(answerText);
        }

        // 2. 尝试提取调用工具的信息
        Matcher matcher = ACTION_PATTERN.matcher(llmOutput);

        if (matcher.find()) {
            String actionName = matcher.group(1).trim();
            String actionInput = matcher.group(2).trim();

            if ("无".equals(actionInput) || "none".equalsIgnoreCase(actionInput)) {
                actionInput = "";
            }

            return ParsedResult.continueWithAction(actionName, actionInput);
        }

        // 3. 兜底处理：既不存在最终推理结果，也不存在工具调用信息
        throw new ReActParseException(
                "格式错误：无法从你的回复中提取到有效的 'Action' 和 'Action Input'，" +
                        "或者你忘记输出 'Final Answer'。请务必严格遵守前面设定的格式约束重新输出。"
        );
    }
}