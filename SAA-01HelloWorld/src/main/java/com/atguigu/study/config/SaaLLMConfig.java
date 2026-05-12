package com.atguigu.study.config;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @auther zzyybs@126.com
 * @create 2025-07-22 0:51
 */
@Configuration
@EnableConfigurationProperties(DashScopeProperties.class)
@RequiredArgsConstructor
public class SaaLLMConfig
{

    /**
     * 方式1:${}
     * 持有yml文件配置：spring.ai.dashscope.api-key=${aliQwen-api}
     */
/*
    @Value("${spring.ai.dashscope.api-key}")
    private String api;

    @Bean
    public DashScopeApi dashScopeApi()
    {
        return DashScopeApi.builder()
                .apiKey(api)
            .build();
    }
*/



    /**
     * 方式2:System.getenv("环境变量")
     * 持有yml文件配置：spring.ai.dashscope.api-key=${DASHSCOPE_API_KEY}
     * @return
     */
/*    @Bean
    public DashScopeApi dashScopeApi()
    {
        return DashScopeApi.builder()
                .apiKey(System.getenv("DASHSCOPE_API_KEY"))
                .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
            .build();
    }*/

    /**
     * 方式3:@EnableConfigurationProperties
     * 持有yml文件配置：spring.ai.dashscope.api-key=${DASHSCOPE_API_KEY}
     * @return
     */


/*    private final DashScopeProperties properties;

    @Bean
    public DashScopeApi dashScopeApi()
    {
        return DashScopeApi.builder()
                .apiKey(properties.apiKey())
            .build();
    }*/


/**
 * 创建并返回 ChatModel
 */
/*    @Bean
    public ChatModel chatModel(DashScopeApi dashScopeApi){
        DashScopeChatOptions chatOptions = DashScopeChatOptions.builder()
                .withModel("deepseek-v3.2")  // 显式声明模型
                .withTemperature(0.7)         // 可选：温度参数
                .withMaxToken(2000)          // 可选：最大token数
                .build();

        // 创建并返回 ChatModel
        return DashScopeChatModel.builder()
                .dashScopeApi(dashScopeApi)
                .defaultOptions(chatOptions)
                .build();
    }*/

}
