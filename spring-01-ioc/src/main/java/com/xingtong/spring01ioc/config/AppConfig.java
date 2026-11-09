package com.xingtong.spring01ioc.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

//@Import()   //输入一个类，可以放config里
@ComponentScan
@Configuration
public class AppConfig {
}
