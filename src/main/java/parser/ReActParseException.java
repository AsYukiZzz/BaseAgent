package parser;

/**
 * 大模型输出非法格式时抛出的自定义异常
 */
public class ReActParseException extends RuntimeException {
    public ReActParseException(String message) {
        super(message);
    }
}