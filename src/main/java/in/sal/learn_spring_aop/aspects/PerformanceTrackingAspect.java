package in.sal.learn_spring_aop.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
@Aspect
public class PerformanceTrackingAspect
{
	
	private Logger logger=LoggerFactory.getLogger(getClass());
	
	//@Around("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.businessAndDataPackageConfig()")
	@Around("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.trackTimeAnnotation()")
	public Object executionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable
	{
		long startTimeMillis=System.currentTimeMillis();
		
		Object returnValue = proceedingJoinPoint.proceed();
		
		long stopTimeMillies=System.currentTimeMillis();
		
		long executionDuration=stopTimeMillies-startTimeMillis;
		
		logger.info("Around Aspect -{} Method execution in {}ms",proceedingJoinPoint,executionDuration);
		
		return returnValue;
	}
}
