package client;

/**
 * LLM 客户端接口
 */
public interface LLMClient {

    /**
     * 向 LLM 发送请求并解析回答
     */
    String requestLLM(String prompt);
}