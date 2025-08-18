package com.leraning.testing;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class ArrayTesting {

	@Test
	void testArray() {
		int[]  expected = {2,4,6,8,10};
		int[]  actual =   {2,4,6,10,8};
		
		Arrays.sort(actual);
		assertArrayEquals(expected, actual);
	
	}

}
