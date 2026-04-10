package universidad.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiApplication {

    public static void main(String[] args) {
        Class<ApiApplication> applicationClass = ApiApplication.class;
        SpringApplication.run(applicationClass, args);
    }

}
