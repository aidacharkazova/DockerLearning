package com.example.dockerlearning;

import com.example.student.StudentServiceApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = StudentServiceApplication.class)
@ActiveProfiles("test")
@Import(TestConfiguration.class)
class DockerLearningApplicationTests {

    @Test
    void contextLoads() {
    }

}
