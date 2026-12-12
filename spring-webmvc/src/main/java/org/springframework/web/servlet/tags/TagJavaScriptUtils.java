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

import org.springframework.web.util.JavaScriptUtils;

/**
 * JavaScript escaping as applied by the tags in this package when
 * their "javaScriptEscape" attribute is enabled.
 *
 * <p>Delegates to {@link JavaScriptUtils#javaScriptEscape(String)} and
 * additionally escapes the backtick ({@code `}) and dollar sign ({@code $})
 * characters, so that an escaped value cannot terminate or inject a
 * {@code ${...}} placeholder into a JavaScript template literal.
 *
 * @see JavaScriptUtils#javaScriptEscape(String)
 * @see <a href="https://spring.io/security/cve-2026-41845">CVE-2026-41845</a>
 * @see <a href="https://github.com/spring-projects/spring-framework/commit/86d99790dbaa8ce6bb1087ef92844d0abfdab015">spring-framework 86d99790</a>
 */
abstract class TagJavaScriptUtils {

	/**
	 * Turn JavaScript special characters into escaped characters,
	 * including the template literal characters {@code `} and {@code $}.
	 * @param input the input string
	 * @return the string with escaped characters
	 */
	static String javaScriptEscape(String input) {
		String escaped = JavaScriptUtils.javaScriptEscape(input);
		if (escaped.indexOf('`') == -1 && escaped.indexOf('$') == -1) {
			return escaped;
		}
		StringBuilder filtered = new StringBuilder(escaped.length() + 16);
		for (int i = 0; i < escaped.length(); i++) {
			char c = escaped.charAt(i);
			if (c == '`') {
				filtered.append("\\u0060");
			}
			else if (c == '$') {
				filtered.append("\\u0024");
			}
			else {
				filtered.append(c);
			}
		}
		return filtered.toString();
	}

}
