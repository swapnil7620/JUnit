package com.learning.testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ShapeTest {

	Shapes shapes = new Shapes();
	
	@Test
	void testComputeSquareArea() {		
		assertEquals(25.0, shapes.computeSquareArea(5));

	
	}
	@Test
	void testComputeCircleArea() {		
		assertEquals(78.5, shapes.computeCircleArea(5),"Area of calculating Cirea is wrong");
	
	}

}
