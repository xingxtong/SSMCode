package org.example.spring.tx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/*
    这里的@EnableTransactionManagement注解：
        开启基于注解的自动化事务管理
        被管理的事务要加注解：Transactional
 */

/*
    Transactional 的事务细节：
        1.transactionManager：事务管理器；控制事务的获取、提交、回滚
            底层默认使用的是哪个事务管理器？
                直接用AutoWired获取对象，然后就能知道了:这里测出来默认使用的是：JdbcTransactionManager管理器；
            事务的原理
                1.事务管理器：JdbcTransactionManager：控制事务获取、提交、回滚
                2.事务拦截器：TransactionInterceptor：控制事务什么时候提交、什么时候回滚
        2.propagation：传播行为（重点），要实现一个事务里的某个小事务出事不回滚，要在小事务的Transactional里设置这个参数，而不是在大事务里设置
            注意：一定要关注异常的传播链
            如果小事务和大事务公用同一个事务，整个属性也会传播，所有小事务的设置项都失效了，只能用大事务的设置
            REQUIRED：支持当前事务，如果不存在则创建新的事务（用的多）
            SUPPORTS：支持当前事务，如果不存在则非事务执行
            MANDATORY：支持当前事务，如果不存在则抛出异常
            REQUIRES_NEW：创建一个新事务，并在存在当前事务的时候挂起当前事务（用的多）
            NESTED：嵌套事务（mysql原生支持）
            NOT_SUPPORTED：非事务执行，如果存在当前事务则暂停
            NEVER：非事务执行，如果存在当前事务则抛出异常

        3.isolation：隔离级别（重点）
            参数(参数都是Isolation类里的枚举参数)：
                    READ_UNCOMMITTED:读未提交（容易脏读）
                    READ_COMMITTED:读已提交，一般就是这个
                    REPEATABLE_READ：可重复读，解决不可重复读问题
        4.timeout(同timeoutString)：超时时间，单位：seconds
            一旦超时，直接回滚
            超时是指：从方法开始，到最后一次数据库操作结束的时间
        5.readOnly(默认false):事务设置为只读，也就是说如果当事务里只有查询的时候可以把这个设置为true，优化性能
        6.rollbackFor(同rollbackForClassName):指明哪些异常需要回滚。不是所有异常都会引起事务回滚。
            异常：
                1.运行时异常(unchecked exception[非受检异常])
                2.编译时异常(checked exception[受检异常])
            回滚的默认机制：
                运行时异常：回滚
                编译时异常：不回滚
            这个参数
                    是一个数组，数组内容是异常的class
                    所以想加哪个异常就把哪个异常的class放进去
            注意：这个参数不是把把回滚机制覆盖而是额外添加一些异常，也就是：运行时异常+额外异常（我们手动加的）
        7.noRollbackFor(同noRollbackForClassName):指定哪些异常不需要回滚
            不回滚的异常：编译时异常+指定不回滚的异常


 */

@EnableTransactionManagement
@SpringBootApplication
public class Spring03TxApplication {

    public static void main(String[] args) {
        SpringApplication.run(Spring03TxApplication.class, args);
    }

}
