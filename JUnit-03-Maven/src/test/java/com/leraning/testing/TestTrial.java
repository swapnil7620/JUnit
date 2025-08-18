package com.leraning.testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.learning.testing.Shapes;

class TestTrial {
	Shapes shapes = new Shapes();

	@Test
	void test() {
		assertEquals(6,3+3);
	}

	
	@Test
	void testComputeSquareArea() {		
		assertEquals(25.0, shapes.computeSquareArea(5));

	
	}
	@Test
	void testComputeCircleArea() {		
		assertEquals(78.5, shapes.computeCircleArea(5),"Area of calculating Cirea is wrong");
	
	}
	
	@Test
	// evaluation of message is not happening if test case is passes
	// This is an efficient way using supplier (using supplier interface)
	void testComputeCircleArea_Supplier() {		
		assertEquals(shapes.computeCircleArea(5), 77.5, ()->"Area of calculating Cirea is wrong");
	
	}
}
