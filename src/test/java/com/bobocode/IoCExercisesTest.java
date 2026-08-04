package com.bobocode;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class IoCExercisesTest {

    @Autowired
    private FooTestRunner fooTestRunner;

    @Autowired
    private InjectWithoutQualifierDemo injectWithoutQualifierDemo;

    @Test
    @DisplayName("Context should load successfully and run test runner")
    void shouldLoadContextAndRunDemo() {

        Assertions.assertThat(fooTestRunner).isNotNull();
        Assertions.assertThat(injectWithoutQualifierDemo).isNotNull();

        Assertions.assertThat(injectWithoutQualifierDemo.getFoo()).isNotNull();


        fooTestRunner.runTests();
    }
}