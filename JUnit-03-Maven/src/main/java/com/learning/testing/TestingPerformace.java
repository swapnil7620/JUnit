package com.learning.testing;

import java.util.Arrays;

public class TestingPerformace {

	public int[] sortingArrayTest(int[] arrayTest) {
		
		for (int i = 0; i < 100000; i++) {
			 Arrays.sort(arrayTest);
		}
		return arrayTest;
	}
}
