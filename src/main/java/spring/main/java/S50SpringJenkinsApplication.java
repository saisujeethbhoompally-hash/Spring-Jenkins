package spring.main.java;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class S50SpringJenkinsApplication {
	//public static Logger logger=LoggerFactory.getLogger(S50SpringJenkinsApplication.class);
	
	
	public static void main(String[] args) {
		logger.info(" S50SpringJenkinsApplication ");
		SpringApplication.run(S50SpringJenkinsApplication.class, args);
	}

}
