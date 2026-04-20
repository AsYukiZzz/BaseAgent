package client.impl;

import client.LLMClient;
import client.OpenAILikeLLMClient;
import org.junit.jupiter.api.Test;
import properties.OpenAILikeLLMProperties;

class LLMClientTest {

    @Test
    void test() {

        OpenAILikeLLMProperties properties = new OpenAILikeLLMProperties();

        LLMClient client = new OpenAILikeLLMClient(properties.getUrl(), properties.getModel(), properties.getKey());

        System.out.println(client.requestLLM("你是谁？"));
    }
}