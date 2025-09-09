package in.sal.learn_spring_aop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sal.learn_spring_aop.business.BusinessService1;
import in.sal.learn_spring_aop.business.BusinessService2;

@SpringBootApplication
public class LearnSpringAopApplication implements CommandLineRunner
{

	private Logger logger=LoggerFactory.getLogger(getClass());
	
	@Autowired
	private BusinessService1 businessService1;
	
	@Autowired
	private BusinessService2 businessService2;
	
	public static void main(String[] args) {
		SpringApplication.run(LearnSpringAopApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception 
	{
		logger.info("Max value return is {} ", businessService1.calculateMax());
		logger.info("Min value return is {} ", businessService2.calculateMin());
	}

}
