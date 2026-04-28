package spring.main.java.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class CustomBeanLifeCycle 
implements InitializingBean,DisposableBean	
{
Logger logger=LoggerFactory.getLogger(CustomBeanLifeCycle.class);
	@Override
	public void afterPropertiesSet() {
		logger.info(" CustomBeanLifeCycle - afterPropertiesSet");
	}
	
	@Override
	public void destroy() {
		logger.info(" CustomBeanLifeCycle - destroy");
	}
}
