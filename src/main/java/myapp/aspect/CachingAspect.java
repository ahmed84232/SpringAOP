package myapp.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
public class CachingAspect {

	private final Map<String, Object> cache = new ConcurrentHashMap<>();

	@Around("@annotation(myapp.annotation.Cache)")
	public Object cache(ProceedingJoinPoint pjp) throws Throwable {

		String key = Arrays.toString(pjp.getArgs());

		if (cache.containsKey(key)) {

			System.out.println("CACHE HIT: " + key.strip());
			return cache.get(key);
		}

		Object result = pjp.proceed();

		cache.put(key, result);
		return result;
	}
}