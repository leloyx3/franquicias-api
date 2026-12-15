package com.ejemplo.franquicias;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.mongodb.uri=mongodb://localhost:27017/franquicias_test"
})
class FranquiciasApplicationTests {

    @Test
    void contextLoads() {
    }
}