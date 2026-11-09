package com.xingtong.spring01ioc.config;

import com.xingtong.spring01ioc.testclass.Car;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CarConfig {

    @Bean(initMethod = "initCar",destroyMethod = "destroyCar")
    public Car car1(){
        Car car = new Car();
        car.setSize(1000);
        car.setPrice(10000);
        car.setName("xiaomi");
        return car;
    }

}
