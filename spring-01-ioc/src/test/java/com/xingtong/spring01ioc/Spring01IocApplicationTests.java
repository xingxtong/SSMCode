package com.xingtong.spring01ioc;

import com.xingtong.spring01ioc.testclass.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * SpringBootTest类：Spring自带的test测试注解
 * 这个类所在的包名要和主程序所在的包名相同才行
 *
 *
 */


@SpringBootTest
class Spring01IocApplicationTests {

     @UUID
     String uid;

    @Test
    void contextLoads() {

        System.out.println(uid);

    }

}
