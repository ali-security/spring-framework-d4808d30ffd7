/*
 * Copyright 2002-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.web.servlet.tags;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests for {@link TagJavaScriptUtils}.
 */
public class TagJavaScriptUtilsTests {

	@Test
	public void escape() {
		StringBuilder sb = new StringBuilder();
		sb.append('"');
		sb.append("'");
		sb.append("\\");
		sb.append("/");
		sb.append("\t");
		sb.append("\n");
		sb.append("\r");
		sb.append("\f");
		sb.append("\b");
		sb.append("\013");
		assertEquals("\\\"\\'\\\\\\/\\t\\n\\n\\f\\b\\v", TagJavaScriptUtils.javaScriptEscape(sb.toString()));
	}

	@Test
	public void escapeLessThanGreaterThanSigns() {
		assertEquals("\\u003C\\u003E", TagJavaScriptUtils.javaScriptEscape("<>"));
	}

	@Test
	public void escapeBacktick() {
		assertEquals("\\u0060", TagJavaScriptUtils.javaScriptEscape("`"));
	}

	@Test
	public void escapeDollar() {
		assertEquals("\\u0024", TagJavaScriptUtils.javaScriptEscape("$"));
	}

	@Test
	public void escapeTemplateLiteralInjection() {
		assertEquals("\\u0060\\u0024{alert(document.cookie)}\\u0060",
				TagJavaScriptUtils.javaScriptEscape("`${alert(document.cookie)}`"));
	}

	@Test
	public void escapeBacktickAndDollarCombinedWithOtherCharacters() {
		assertEquals("\\\\\\u0060 \\' \\\" \\u0024\\\\ \\u003C\\/script\\u003E",
				TagJavaScriptUtils.javaScriptEscape("\\` ' \" $\\ </script>"));
	}

	@Test
	public void escapeWithoutSpecialCharacters() {
		assertEquals("plain text 123", TagJavaScriptUtils.javaScriptEscape("plain text 123"));
		assertEquals("", TagJavaScriptUtils.javaScriptEscape(""));
	}

}
