package com.klu.hospital; // ✅ change package name to match your main class

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = HospitalApplication.class) // ✅ link to your main Spring Boot class
class HospitalApplicationTests {

    @Test
    void contextLoads() {
        // simple context load test
    }
}
