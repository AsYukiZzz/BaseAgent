import agent.Agent;
import agent.ReActAgent;

import java.util.Scanner;

/**
 * ReAct 示例程序启动入口
 */
public class ReActExampleApplication {
    public static void main(String[] args) {
        // 1. 获取用户输入
        System.out.print("请输入你的问题：");
        Scanner sc = new Scanner(System.in);

        // 2. 初始化 Agent 实例
        Agent agent = new ReActAgent();

        // 3. 运行并获取结果
        System.out.println(agent.run(sc.nextLine()));
    }
}