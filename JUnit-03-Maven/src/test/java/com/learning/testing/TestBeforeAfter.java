package com.learning.testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TestBeforeAfter {
	
	public TestBeforeAfter() {
		System.out.println("TestBeforeAfte Constructor");
	}

	@BeforeAll
	 void beforeAll() {

		System.out.println("Before All");
	}

	Shapes shapes;

	@BeforeEach
	void init() {
		shapes = new Shapes();
		System.out.println("Before Test");
	}

	@Test
	void testComputeSquareArea() {

		assertEquals(25.0, shapes.computeSquareArea(5));
		System.out.println("testComputeSquareArea");

	}

	@Test
	void testComputeCircleArea() {

		assertEquals(78.5, shapes.computeCircleArea(5), "Area of calculating Cirea is wrong");
		System.out.println("testComputeCircleArea");

	}

	@AfterEach
	void destroy() {
		System.out.println("destroy");
	}
	
	@AfterAll
   	void afterAll(){
		System.out.println("After All");
	}
}
