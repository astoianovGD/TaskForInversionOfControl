package com.bobocode;

import org.springframework.stereotype.Component;

@Component
public class InjectWithoutQualifierDemo {

    // We have two beans of type Foo: fooInterfaceBean and fooClassBean.
    // If we name the field exactly the same as the name of the bean we need,
    // Spring will inject it automatically WITHOUT any @Qualifier!
    private final Foo fooInterfaceBean;

    public InjectWithoutQualifierDemo(Foo fooInterfaceBean) {
        this.fooInterfaceBean = fooInterfaceBean;
    }

    public Foo getFoo() {
        return fooInterfaceBean;
    }
}