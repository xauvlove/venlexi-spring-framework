package com.xauv.mybatis.log;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

/**
 * 测试用例 2:XauvLogger 日志扩展类的核心行为
 *
 * XauvLogger 的设计目的:JUL 默认日志级别较高,导致 MyBatis 的
 * debug / trace 日志无法输出。该类将 isDebugEnabled() 与
 * isTraceEnabled() 恒定为 true,从而"降低"日志门槛。
 * 本测试验证这一约定,以及各日志方法可被正常调用(不抛异常)。
 */
public class XauvLoggerTest {

	@Test
	public void testDebugAndTraceAlwaysEnabled() {
		XauvLogger logger = new XauvLogger();

		assertTrue("isDebugEnabled() 应恒为 true", logger.isDebugEnabled());
		assertTrue("isTraceEnabled() 应恒为 true", logger.isTraceEnabled());
	}

	@Test
	public void testLogMethodsDoNotThrow() {
		XauvLogger logger = new XauvLogger();

		// 以下调用均应正常执行(JUL 输出),不允许抛出异常
		logger.debug("debug message");
		logger.trace("trace message");
		logger.warn("warn message");
		logger.error("error message");
		logger.error("error with throwable", new IllegalStateException("boom"));
	}
}
