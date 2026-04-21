package client.impl;

import org.junit.jupiter.api.Test;
import parser.ParsedResult;
import parser.Parser;
import parser.impl.ReActParser;

public class ParserTest {

    @Test
    void test() {
        String text1 = "Thought: 我需要查一下 2026 年世界杯的举办国家是哪里。\nAction: WebSearch\nAction Input: 2026 世界杯 举办国家";
        String text2 = "Thought: 我不需要向外发送任何关键词，只需要调用本地的系统时间工具即可。\nAction: GetCurrentTime\nAction Input: 无";
        String text3 = "Thought: 我已经收集到了全部必要信息，可以回答用户了。\nFinal Answer: 2026 年国际足联世界杯将由美国、加拿大和墨西哥联合举办。";

        Parser parser = new ReActParser();

        // 有参工具调用
        ParsedResult res1 = parser.parse(text1);
        System.out.println("Text 1 -> isFinish: " + res1.isFinish() + ", Tool: " + res1.getActionName() + ", Input: " + res1.getActionInput());

        // 无参工具调用
        ParsedResult res2 = parser.parse(text2);
        System.out.println("Text 2 -> isFinish: " + res2.isFinish() + ", Tool: " + res2.getActionName() + ", Input: [" + res2.getActionInput() + "]");

        // 最终推理结果
        ParsedResult res3 = parser.parse(text3);
        System.out.println("Text 3 -> isFinish: " + res3.isFinish() + ", Answer: " + res3.getFinalAnswer());

        // 错误格式
        ParsedResult res4 = parser.parse("123");
        System.out.println("Text 3 -> isFinish: " + res4.isFinish() + ", Answer: " + res4.getFinalAnswer());
    }
}