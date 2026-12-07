package com.xauv.springframework.context.imitate.aop.proxyHandler;

import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MyInvocationHandlerTest {

	public interface Greeter {
		String greet(String name);
	}

	@Test
	public void delegatesInvocationToTarget() {
		AtomicInteger invocationCount = new AtomicInteger();
		Greeter target = name -> {
			invocationCount.incrementAndGet();
			return "Hello, " + name;
		};
		Greeter proxy = (Greeter) Proxy.newProxyInstance(
				Greeter.class.getClassLoader(), new Class<?>[] {Greeter.class},
				new MyInvocationHandler(target));

		assertEquals("Hello, Spring", proxy.greet("Spring"));
		assertEquals(1, invocationCount.get());
	}
}
