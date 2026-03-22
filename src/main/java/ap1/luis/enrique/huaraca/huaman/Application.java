package ap1.luis.enrique.huaraca.huaman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@SpringBootApplication
@EnableReactiveMongoRepositories(basePackages = "ap1.luis.enrique.huaraca.huaman.repository")
@ComponentScan(basePackages = "ap1.luis.enrique.huaraca.huaman")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}