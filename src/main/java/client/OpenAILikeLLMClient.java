package client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * 遵循 OpenAI API 协议的 LLMClient 实现类
 */
public class OpenAILikeLLMClient implements LLMClient {
    private final String apiUrl;
    private final String apiKey;
    private final String modelName;
    private final HttpClient httpClient;
    private final Gson gson;

    public OpenAILikeLLMClient(String apiUrl, String modelName, String apiKey) {
        this.apiUrl = apiUrl;
        this.apiKey = apiKey;
        this.modelName = modelName;
        this.gson = new Gson();
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(60))
                .build();
    }

    /**
     * 向大模型发送请求
     */
    public String requestLLM(String prompt) {

        // 1. 构造请求体
        String requestPayload = buildRequestPayload(modelName, prompt);

        // 2. 构造整体请求
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl))
                .header("Content-Type", "applicant/json")
                .header("Authorization", "Bearer " + apiKey)
                .timeout(Duration.ofSeconds(60))
                .POST(HttpRequest.BodyPublishers.ofString(requestPayload))
                .build();

        try {
            // 3. 发送请求并获取响应
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("请求 LLM 失败，状态码：" + response.statusCode() + "，响应体：" + response.body());
            }

            // 4. 解析响应
            return parseResponsePayLoad(response.body());

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException("请求 LLM 异常", e);
        }

    }

    /**
     * 构造请求体
     * <p>
     * * @formatter:off
     * {
     *   "model": "modelName",
     *   "messages": [
     *     {
     *       "role": "system",
     *       "content": "你是一个有用的助手。请严格遵守特定的输出格式。"
     *     },
     *     {
     *       "role": "user",
     *       "content": "请问法国的首都及当地现在的气温是多少？"
     *     }
     *   ],
     *   "temperature": 0.2,
     *   "max_tokens": 1024,
     *   "top_p": 1,
     *   "stream": false,
     *   "stop": ["Observation:", "\nObservation:"],
     *   "presence_penalty": 0.0,
     *   "frequency_penalty": 0.0
     * }
     * * @formatter:on
     */
    public String buildRequestPayload(String model, String prompt) {
        JsonObject root = new JsonObject();
        root.addProperty("model", model);

        JsonArray messageArray = new JsonArray();

        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", "你是一个有用的人工助手");
        messageArray.add(systemMessage);

        JsonObject userMessage = new JsonObject();
        userMessage.addProperty("role", "user");
        userMessage.addProperty("content", prompt);
        messageArray.add(userMessage);

        root.add("messages", messageArray);
        root.addProperty("temperature", 0.2);
        root.addProperty("max_tokens", 1024);
        root.addProperty("top_p", 1);
        root.addProperty("stream", false);
        root.addProperty("presence_penalty", 0.0);
        root.addProperty("frequency_penalty", 0.0);

        return gson.toJson(root);
    }

    /**
     * 解析构造体
     * <p>
     * * @formatter:off
     * {
     *   "id": "chatcmpl-1234567890abcdef",
     *   "object": "chat.completion",
     *   "created": 1700000000,
     *   "model": "gpt-4o-2024-05-13",
     *   "system_fingerprint": "fp_44709d6fcb",
     *   "choices": [
     *     {
     *       "index": 0,
     *       "message": {
     *         "role": "assistant",
     *         "content": "Thought: 用户需要知道法国首都和当前气温。\nAction: Search_Weather\nAction Input: 法国首都"
     *       },
     *       "logprobs": null,
     *       "finish_reason": "stop"
     *     }
     *   ],
     *   "usage": {
     *     "prompt_tokens": 45,
     *     "completion_tokens": 28,
     *     "total_tokens": 73
     *   }
     * }
     * * @formatter:on
     */
    public String parseResponsePayLoad(String responsePayload) {
        JsonObject payload = gson.fromJson(responsePayload, JsonObject.class);

        if (!payload.has("choices")) {
            throw new RuntimeException("解析 LLM 返回文本失败：不存在名为 choices 的键");
        }
        JsonArray choices = payload.getAsJsonArray("choices");

        if (choices.isEmpty()) {
            throw new RuntimeException("解析 LLM 返回文本失败：键 choices 中无内容");
        }
        JsonObject firstChoices = choices.get(0).getAsJsonObject();

        if (!firstChoices.has("message")) {
            throw new RuntimeException("解析 LLM 返回文本失败：choices 条目中不存在名为 messages 的键");
        }
        JsonObject message = firstChoices.getAsJsonObject("message");

        if (!message.has("content")) {
            throw new RuntimeException("解析 LLM 返回文本失败：messages 内不存在名为 content 的键");
        }
        return message.get("content").getAsString();
    }
}