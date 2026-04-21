package parser;

/**
 * 解析结果
 */
public class ParsedResult {
    // 执行结束标志
    private final boolean isFinish;

    // 最终返回结果
    private final String finalAnswer;

    // 目标工具名称与参数
    private final String actionName;
    private final String actionInput;

    private ParsedResult(boolean isFinish, String actionName, String actionInput, String finalAnswer) {
        this.isFinish = isFinish;
        this.actionName = actionName;
        this.actionInput = actionInput;
        this.finalAnswer = finalAnswer;
    }

    /**
     * 创建一个包含调用工具信息的解析结果
     */
    public static ParsedResult continueWithAction(String actionName, String actionInput) {
        return new ParsedResult(false, actionName, actionInput, null);
    }

    /**
     * 创建一个包含最终推理结果的解析结果
     */
    public static ParsedResult finishWithAnswer(String finalAnswer) {
        return new ParsedResult(true, null, null, finalAnswer);
    }

    public boolean isFinish() {
        return isFinish;
    }

    public String getActionName() {
        return actionName;
    }

    public String getActionInput() {
        return actionInput;
    }

    public String getFinalAnswer() {
        return finalAnswer;
    }
}