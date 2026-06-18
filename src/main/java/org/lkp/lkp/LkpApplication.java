package org.lkp.lkp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.lkp.lkp.**.mapper")
public class LkpApplication {

    public static void main(String[] args) {
        SpringApplication.run(LkpApplication.class, args);
    }

}
