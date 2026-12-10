package myapp.order;

import myapp.annotation.Cache;
import org.springframework.stereotype.Component;

@Component
public class OrderImpl {

	@Cache
	public String getOrderById(String id) {

		System.out.println(id);

        return id;
	}

	public void testThrows() {
		throw new IllegalStateException("Intentional exception to test the aspect");
	}
}
