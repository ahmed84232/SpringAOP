package myapp.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

	@Before("execution(public * *(..))")
	public void logBefore(JoinPoint joinPoint) {
		System.out.println("Calling: " + joinPoint.getSignature().getName());
//		System.out.println("Args: " + Arrays.toString(joinPoint.getArgs()));
	}

	@AfterReturning(pointcut = "execution(* *(..))", returning = "result")
	public void logSuccess(JoinPoint jp, Object result) {
		System.out.println("SUCCESS: " + jp.getSignature().getName() + " returned " + result);

	}

	@After("execution(* *(..))")
	public void logAfter(@NonNull JoinPoint jp) {
		System.out.println("APP continues anyway from here");
	}

	@AfterThrowing(pointcut = "execution(* *(..))", throwing = "ex")
	public void logFailure(JoinPoint jp, Exception ex) {
		System.out.println("ERROR in " + jp.getSignature().getName() + ": " + ex.getMessage());
	}

	@Around("execution(* *(..))")
	public Object logAround(ProceedingJoinPoint pjp) throws Throwable {

		double start = System.currentTimeMillis();
		System.out.println("Start: " + pjp.getSignature().getName());

		Object result = pjp.proceed();

		double end = System.currentTimeMillis();
		System.out.println("Result was: " + result);

		System.out.println("TIME: " + (end - start)/60);

		return result;
	}

}