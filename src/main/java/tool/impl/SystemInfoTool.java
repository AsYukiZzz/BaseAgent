package tool.impl;

import tool.LLMTool;

/**
 * 获取系统信息的工具类
 */
public class SystemInfoTool implements LLMTool {

    @Override
    public String getName() {
        return "SystemInfo";
    }

    @Override
    public String getDescription() {
        return "获取当前操作系统的基本信息";
    }

    @Override
    public String execute(Object o) {
        String osName = System.getProperty("os.name");
        String osVersion = System.getProperty("os.version");
        String osArch = System.getProperty("os.arch");
        return String.format("操作系统名称: %s, 版本: %s, 架构: %s", osName, osVersion, osArch);
    }
}