import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;

public class Main {
	static void main(String[] args) {

		ProxyFactory factory = new ProxyFactory();

		NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
		pointcut.setMappedName("pay");

		factory.setTarget(new PaymentImpl());
//		factory.addAdvice(new LoggingAdvice());
//		factory.addAdvice(new BeforeAdvice());
		factory.addAdvice(new AfterAdvice());
		factory.addAdvice(new AdviceForThrows());

		factory.addAdvisor(new DefaultPointcutAdvisor(pointcut, new BeforeAdvice()));

		Payment proxy = (Payment) factory.getProxy();

		proxy.pay(100);
		System.out.println();
		proxy.refund();
	}
}
