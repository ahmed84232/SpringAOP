package myapp;

import myapp.config.AppConfig;
import myapp.order.OrderImpl;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
			OrderImpl order = context.getBean(OrderImpl.class);

			order.getOrderById("1");
			order.getOrderById("1");
			order.getOrderById("1");
			try {
				order.testThrows();
			} catch (Exception e) {
				System.out.println("test");
			}


		}
	}
}
