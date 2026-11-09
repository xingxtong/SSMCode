package com.xingtong.spring01ioc;

import com.xingtong.spring01ioc.controller.PersonControl;
import com.xingtong.spring01ioc.service.UserService;
import com.xingtong.spring01ioc.service.gzService;
import com.xingtong.spring01ioc.testclass.Car;
import com.xingtong.spring01ioc.testclass.Cat;
import com.xingtong.spring01ioc.testclass.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

//这一般是Spingboot的主入口类，

@ComponentScan(basePackages = "com.xingtong.spring01ioc")   //批量扫描bean，只扫描利用Spring相关注解注册到容器的组件
@SpringBootApplication
public class Spring01IocApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        Car bean = run.getBean("car1",Car.class);
        System.out.println(bean);
    }


    public static void test06(String[] args) throws IOException {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        Cat bean = run.getBean(Cat.class);
        System.out.println(bean);
    }

    public static void test05(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        gzService bean = run.getBean(gzService.class);
        bean.getEnv();

    }

    public static void test04(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        UserService bean = run.getBean(UserService.class);
        System.out.println("UserService"+bean);


    }

    public static void test03(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        PersonControl bean = run.getBean(PersonControl.class);
        System.out.println("Control："+bean);
        System.out.println("Service： " + bean.getPersonService());
        System.out.println("BaseDao： " + bean.getBaseDao());

    }

    /**
     * 第三方组件想要进入容器：
     * 1.自己建个方法，去new
     * 2.@Import()
     */

    /**
     *  spring提供了快速的快速mvc分层
     *  1.@Controller   控制器
     *  2.@Service      服务层
     *  3.@Repository   持久层
     *  4.@Component    组件
     * */



    public static void test02(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        String[] beanDefinitionNames = run.getBeanDefinitionNames();
        for (String s : beanDefinitionNames) {
            System.out.println(s);
        }
        Map<String, Person> beansOfType = run.getBeansOfType(Person.class);
        System.out.println(beansOfType);
    }


    /**
     * 框架的底层配置用：配置文件或者配置类：
     * 配置类：分类管理组件的类     使用configuration注解
     * 而且配置类也是一个组件
     *
     *
    * 组件的实例创建时机：容器启动过程中就会创建组件
    * 容器中的组件默认是单例的
    * */

    public static void test1(String[] args) {
        //1.跑一个Spring 应用
        //2.有个接口：ApplicationContext：Spring应用上下文对象，这就是Ioc容器
        ConfigurableApplicationContext run = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println(run);

        //3.获取容器中所有组件的名字：容器装什么东西，Spring启动会有很多默认组件
        //注：容器中每个组件都有其自己的名字，名字就是方法名
//        String[] beanDefinitionNames = run.getBeanDefinitionNames();
//        for (String s : beanDefinitionNames) {
//            System.out.println(s);
//        }

        //4，获取容器中的组件对象
        //组件的四大特性；名字、类型、对象、作用域
        //按组件名获取组件
        Person persons = (Person)run.getBean("persons");
        System.out.println(persons);

        //按类获取组件
        Person bean = run.getBean(Person.class);
        System.out.println(bean);

        //按类获取容器中的所有组件
        Map<String, Person> beansOfType = run.getBeansOfType(Person.class);

        //按照类型+名字
        Person bean1 = run.getBean("persons", Person.class);
    }


}
