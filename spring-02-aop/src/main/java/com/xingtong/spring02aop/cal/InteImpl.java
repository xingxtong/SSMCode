package com.xingtong.spring02aop.cal;

public class InteImpl implements Inte {

    /**
     * 日志添加方法：
     * 1.硬编码，会耦合过深，导致（通用逻辑+专用逻辑耦合过深）
     * 2.静态代理：
     *      定义：
     *          1.定义一个代理对象，包装组件。之后业务的执行从代理开始，不直接调用组件
     *          2.代理对象是目标对象的接口的子类型
     *      特点：定义期间就指定好了代理关系
     *      优点：同一种类型的所有对象都能代理
     *      缺点：范围太小，只能负责部分的接口代理功能
     *
     * 3.动态代理：  运行期间才决定好的代理关系（拦截器）
     *      定义：目标对象在执行期间会被自动拦截，插入指定逻辑
     *      优点：可以代理任何东西
     *      缺点：复杂，不好写
     *
     * @param k
     * @param j
     * @return
     */

    @Override
    public int add(int k, int j) {
        return k + j;
    }

    @Override
    public int sub(int k, int j) {
        return k/j;
    }
}
