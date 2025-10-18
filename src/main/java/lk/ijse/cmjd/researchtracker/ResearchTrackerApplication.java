package lk.ijse.cmjd.researchtracker;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class ResearchTrackerApplication {
	public static void main(String[] args) { SpringApplication.run(ResearchTrackerApplication.class, args); }
	@Bean
	public ModelMapper modelMapper(){ return new ModelMapper(); }
}
