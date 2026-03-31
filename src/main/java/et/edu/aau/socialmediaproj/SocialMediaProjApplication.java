package et.edu.aau.socialmediaproj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients; // Add this!

@SpringBootApplication
@EnableFeignClients
public class SocialMediaProjApplication {

    public static void main(String[] args) {
        SpringApplication.run(SocialMediaProjApplication.class, args);
    }

}
