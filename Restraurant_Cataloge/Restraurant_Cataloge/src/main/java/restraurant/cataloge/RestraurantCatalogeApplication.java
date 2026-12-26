package restraurant.cataloge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class RestraurantCatalogeApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestraurantCatalogeApplication.class, args);
	}

	@Bean
	public RestClient getRestClient(RestClient.Builder builder) {
		return builder.build();
	}
	@Bean
	public RestClient.Builder getBuilder(){
		return RestClient.builder();
	}
}