package com.xingtong.spring01ioc.service;


import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

/**
 * 感知接口：xxxAware
 * 例如：EnvironmentAware实现这个接口后，
 * 就可以使用接口中的方法，（例如这个接口可以获取环境变量）
 *
 */

@Service
public class gzService implements EnvironmentAware {

    private Environment e;


    public void getEnv(){
        System.out.println(e.getProperty("OS"));
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.e=environment;
    }
}
