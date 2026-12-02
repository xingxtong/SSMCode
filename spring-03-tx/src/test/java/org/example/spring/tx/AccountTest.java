package org.example.spring.tx;

import org.example.spring.tx.Service.Impl.UserServiceImpl;
import org.example.spring.tx.Service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;



@SpringBootTest
public class AccountTest {

    @Autowired
    UserService userService=new UserServiceImpl();

    @Test
    void test1(){
        System.out.println(userService.buyBookById("小明",1,3));
    }

}
