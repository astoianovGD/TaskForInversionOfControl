package com.bobocode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FinalFieldDemo {

    private final FooConfig fooConfig;

    public FinalFieldDemo(FooConfig fooConfig) {
        this.fooConfig = fooConfig;
    }
}