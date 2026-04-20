package properties;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 遵循 OpenAI API 协议的 LLMProperties 实现类
 */
public class OpenAILikeLLMProperties {
    /**
     * 请求 URL
     */
    private final String url;

    /**
     * 模型名称
     */
    private final String model;

    /**
     * API Key
     */
    private final String key;

    public OpenAILikeLLMProperties() {
        // 1. 从配置文件中获取 url、model
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException("配置文件 config.properties 不存在");
            }
            Properties props = new Properties();
            props.load(is);

            url = props.getProperty("llm.url");
            model = props.getProperty("llm.model");

            if (url.isBlank() || model.isBlank()) {
                throw new RuntimeException("配置文件 config.properties 中的 url、model 配置不合法");
            }

        } catch (IOException e) {
            throw new RuntimeException("读取配置文件 config.properties 发生错误");
        }

        // 2. 从项目环境变量文件 .env 中获取 apiKey
        Dotenv dotenv = Dotenv.load();
        key = dotenv.get("OPENAI_API_KEY");

        if (key.isBlank()){
            throw new RuntimeException("本地环境变量文件 .env 中的 OPEN_KEY_API 配置不合法");
        }
    }

    public String getUrl() {
        return this.url;
    }

    public String getModel() {
        return this.model;
    }

    public String getKey() {
        return this.key;
    }
}