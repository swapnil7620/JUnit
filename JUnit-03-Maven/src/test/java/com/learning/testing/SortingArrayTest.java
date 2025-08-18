package com.learning.testing;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class SortingArrayTest {

	SortingArray array = new SortingArray();
	@Test
	void toTestSortinngArray() {
		/*
		try {
		int[]  unsortedArray = {5,3,1,10};
	     int[] sortedArray  =	array.sortingArray(unsortedArray);
		
	     
	     for (int ele : sortedArray) {
			System.out.println(ele);
		}
	     	fail();
		}
		catch (NullPointerException e) {
			System.out.println("Ecpetion occurs");
		}
		*/
		
		int[] unsortedArray = null;
		assertThrows(NullPointerException.class,()-> array.sortingArray(unsortedArray) );
	}

}
