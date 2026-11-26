package com.xingtong.spring02aop.controller;

import com.xingtong.spring02aop.cal.Inte;
import com.xingtong.spring02aop.cal.InteImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InteController {

//    @Bean
//    public Inte i1(){
//        return new InteImpl();
//    }

    @Bean
    public InteImpl i2(){
        return new InteImpl();
    }

}
