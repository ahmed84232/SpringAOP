//package myapp;
//
//import org.aopalliance.intercept.MethodInterceptor;
//import org.aopalliance.intercept.MethodInvocation;
//
//public class LoggingAdvice implements MethodInterceptor {
//
//
//
//	@Override
//	public Object invoke(MethodInvocation invocation) throws Throwable {
//
//		System.out.println(invocation.getMethod().getName() + ": ");
//		Object result = invocation.proceed();
//		System.out.println("Method ran successfully");
//		return result;
//	}
//}
