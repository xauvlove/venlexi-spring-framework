package com.xauv.mybatis.pojo;

import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * 测试用例 1:User POJO 的基本行为
 *
 * 验证 getter / setter 的读写一致性,以及 toString() 的输出内容。
 */
public class UserTest {

	@Test
	public void testGettersAndSetters() {
		User user = new User();
		Date now = new Date();

		user.setId(1L);
		user.setUsername("xauv");
		user.setPassword("secret");
		user.setPhone("13800138000");
		user.setCreated(now);

		assertEquals(Long.valueOf(1L), user.getId());
		assertEquals("xauv", user.getUsername());
		assertEquals("secret", user.getPassword());
		assertEquals("13800138000", user.getPhone());
		assertEquals(now, user.getCreated());
	}

	@Test
	public void testToStringContainsFields() {
		User user = new User();
		user.setId(2L);
		user.setUsername("venlexi");

		String text = user.toString();

		assertNotNull(text);
		assertTrue("toString 应包含 id", text.contains("id=2"));
		assertTrue("toString 应包含 username", text.contains("username='venlexi'"));
	}
}
