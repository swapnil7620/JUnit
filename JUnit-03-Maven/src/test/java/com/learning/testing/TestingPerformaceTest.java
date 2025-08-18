package com.learning.testing;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.Test;

class TestingPerformaceTest {

	@Test
	void test_Sorting_Method_Performace() {
		
	   TestingPerformace testingPerformace = new TestingPerformace();
	   int[] unsorted= {2,4,3};
	   assertTimeout(Duration.ofMillis(11), ()-> testingPerformace.sortingArrayTest(unsorted));
	}

}
