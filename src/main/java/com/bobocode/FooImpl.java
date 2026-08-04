package com.bobocode;

import org.springframework.stereotype.Component;

@Component("fooImpl")
public class FooImpl implements Foo {
    @Override
    public void printMessage() {
        System.out.println("Hello from FooImpl!");
    }
}