package com.learning.testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReverseStringTest {

	@Test
	void test() {
		
		// Alt +shift +i // to make in inline
		ReverseString reverseString = new ReverseString();
		assertEquals("avaj",reverseString.reverseString("java"));
		assertEquals("nohtyp",reverseString.reverseString("python"));	
		
	}
	@Test
	void test2() {
		ReverseString reverseString = new ReverseString();
		assertEquals(2, reverseString.divide(10, 5));
	}
	

}

