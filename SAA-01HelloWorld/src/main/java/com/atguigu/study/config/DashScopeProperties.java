package com.atguigu.study.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.ai.dashscope")
public record DashScopeProperties (String apiKey){
}
