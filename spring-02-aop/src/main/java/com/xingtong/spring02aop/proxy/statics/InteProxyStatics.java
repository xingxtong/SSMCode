package com.xingtong.spring02aop.proxy.statics;

import com.xingtong.spring02aop.cal.Inte;


//静态
public class InteProxyStatics implements Inte {

    Inte inte;

    public InteProxyStatics(Inte inte){
        this.inte=inte;
    }

    @Override
    public int add(int k, int j) {
        System.out.println(k+"+"+j);
        inte.add(k,j);
        return 0;
    }

    @Override
    public int sub(int k, int j) {
        System.out.println(k+"-"+j);
        inte.sub(k,j);

        return 0;
    }
}
