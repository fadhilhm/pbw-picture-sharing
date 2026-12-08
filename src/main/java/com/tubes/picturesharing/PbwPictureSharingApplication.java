package com.tubes.picturesharing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class PbwPictureSharingApplication {

    public static void main(String[] args) {
        SpringApplication.run(PbwPictureSharingApplication.class, args);
    }

}
