package tool.impl;

import tool.LLMTool;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 获取当前时间的工具类
 */
public class CurrentTimeTool implements LLMTool {

    @Override
    public String getName() {
        return "CurrentTime";
    }

    @Override
    public String getDescription() {
        return "获取当前系统的时间";
    }

    @Override
    public String execute(Object o) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "当前时间是: " + now.format(formatter);
    }
}