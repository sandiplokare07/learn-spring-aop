package in.sal.learn_spring_aop.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

//1.Configuration
@Configuration
//2.AOP
@Aspect
public class LoggingAspect {
	private Logger logger = LoggerFactory.getLogger(getClass());

	// PointCut - When?
	// execution(* Package.*.*(..))
	// @Pointcut("execution(* in.sal.learn_spring_aop.business.*.*(..))")
	//@Before("execution(* in.sal.learn_spring_aop.business.*.*(..))")
	//@Before("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.businessAndDataPackageConfig()")
	@Before("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.allPackageConfigBean()")
	public void logMethodCallBeforeExecution(JoinPoint joinPoint) {
		// Logic - What?
		logger.info("Before Aspect - {} Method is called with arguments - {} ", joinPoint, joinPoint.getArgs());
	}

	//@After("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.businessPackageConfig()")
	@After("in.sal.learn_spring_aop.aspects.CommonPointcutConfig.businessPackageConfigBean()")
	public void logMethodCallAfterExecution(JoinPoint joinPoint) {
		logger.info("After Aspect - {} has executed ", joinPoint);
	}

	@AfterThrowing(pointcut = "in.sal.learn_spring_aop.aspects.CommonPointcutConfig.businessAndDataPackageConfig()",
				throwing = "exception")
	public void logMethodCallAfterException(JoinPoint joinPoint, Exception exception) {
		logger.info("AfterThrowing Aspect - {} has thrown an exception - {} ", joinPoint, exception);
	}

	//@AfterReturning(pointcut = "in.sal.learn_spring_aop.aspects.CommonPointcutConfig.dataPackageConfig()",
	//		returning = "resultValue")
	@AfterReturning(pointcut = "in.sal.learn_spring_aop.aspects.CommonPointcutConfig.dataPackageConfigBean()",
	returning = "resultValue")
	public void logMethodCallAfterSuccessfullExecution(JoinPoint joinPoint, Object resultValue) {
		logger.info("AfterReturning Aspect - {} has returned - {} ", joinPoint, resultValue);
	}
}
