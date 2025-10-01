package sqlapiserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication
@EnableJpaRepositories("com.example.sqlapiserver")
@EntityScan("com.example.sqlapiserver")
@ComponentScan(basePackages = {"com.example.sqlapiserver"}) 
public class SqlApiServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(SqlApiServerApplication.class, args);
    }
}
