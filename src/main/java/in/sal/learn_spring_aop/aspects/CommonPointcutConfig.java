package in.sal.learn_spring_aop.aspects;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointcutConfig 
{
	@Pointcut("execution(* in.sal.learn_spring_aop.*.*.*(..))")
	public void businessAndDataPackageConfig() {}
	
	@Pointcut("execution(* in.sal.learn_spring_aop.business.*.*(..))")
	public void businessPackageConfig() {}
	
	@Pointcut("execution(* in.sal.learn_spring_aop.data.*.*(..))")
	public void dataPackageConfig() {}
	
	@Pointcut("bean(*Service*)")
	public void allPackageConfigBean() {}
	
	@Pointcut("bean(*businessService*)")
	public void businessPackageConfigBean() {}
	
	@Pointcut("bean(*dataService*)")
	public void dataPackageConfigBean() {}
	
	@Pointcut("@annotation(in.sal.learn_spring_aop.annotation.TrackTime)")
	public void trackTimeAnnotation() {}
	
}
