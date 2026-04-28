package spring.main.java.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class AnnotationBeanLifeCycle {
	Logger logger=LoggerFactory.getLogger(AnnotationBeanLifeCycle.class);
	
	@PostConstruct
	public void afterPropertiesSet() {
		logger.info(" AnnotationBeanLifeCycle - @PostConstruct afterPropertiesSet");
	}
	@PreDestroy
	public void destroy() {
		logger.info(" AnnotationBeanLifeCycle - @PreDestroy destroy");
	}
}
