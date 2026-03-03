package com.klu.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.klu")  // 🔥 must cover model package
public class AppConfig {
}
