package com.bobocode;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FooConfig {

    @Bean
    public Foo fooInterfaceBean(FooImpl fooImpl) {
        return fooImpl;
    }

    @Bean
    public FooImpl fooClassBean() {
        return new FooImpl();
    }
}