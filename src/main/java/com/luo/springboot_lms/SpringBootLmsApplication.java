package com.luo.springboot_lms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.luo.springboot_lms.mapper")
public class SpringBootLmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootLmsApplication.class, args);
    }

}
