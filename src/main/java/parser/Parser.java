package parser;

/**
 * 解析器接口
 */
public interface Parser {

    /**
     * 解析目标文本并返回解析结果
     */
    ParsedResult parse(String text);
}