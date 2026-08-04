package com.bobocode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FooTestRunner {

    @Autowired
    private Foo fooInterfaceBean;

    @Autowired
    private FooImpl fooClassBean;

    public void runTests() {
        System.out.println("Interface bean class: " + fooInterfaceBean.getClass().getName());
        System.out.println("Class bean class: " + fooClassBean.getClass().getName());
    }
}