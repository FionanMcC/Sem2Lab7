package ie.atu.sem2lab7;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients

public class Sem2Lab7Application {

    public static void main(String[] args) {
        SpringApplication.run(Sem2Lab7Application.class, args);
    }

}
