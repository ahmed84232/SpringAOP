package myapp.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

//	@Before("execution(public * *(..))")
//	public void logBefore(JoinPoint joinPoint) {
//		System.out.println("Calling: " + joinPoint.getSignature().getName());
//		System.out.println("Args: " + Arrays.toString(joinPoint.getArgs()));
//	}
//
//	@After("execution(* *(..))")
//	public void logAfter(JoinPoint jp) {
//		System.out.println("AFTER (always runs): " + jp.getSignature());
//	}
//
//	@AfterReturning(pointcut = "execution(* *(..))", returning = "result")
//	public void logSuccess(JoinPoint jp, Object result) {
//		System.out.println("SUCCESS: " + jp.getSignature() + " returned " + result);
//	}
//
//	@AfterThrowing(pointcut = "execution(* *(..))", throwing = "ex")
//	public void logFailure(JoinPoint jp, Exception ex) {
//		System.out.println("ERROR in " + jp.getSignature() + ": " + ex.getMessage());
//	}
//
//	@Around("execution(* *(..))")
//	public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
//		long start = System.currentTimeMillis();
//		System.out.println("START: " + pjp.getSignature());
//		Object result = pjp.proceed();
//		long end = System.currentTimeMillis();
//		System.out.println("END: " + pjp.getSignature());
//		System.out.println("TIME: " + (end - start));
//		return result;
//	}

}