package tool.impl;

import tool.LLMTool;
import java.util.Random;

/**
 * 生成随机数的工具类
 */
public class RandomNumberTool implements LLMTool {

    @Override
    public String getName() {
        return "RandomNumber";
    }

    @Override
    public String getDescription() {
        return "生成一个 1 到 100 之间的随机整数";
    }

    @Override
    public String execute(Object o) {
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1;
        return "生成的随机数是: " + randomNumber;
    }
}