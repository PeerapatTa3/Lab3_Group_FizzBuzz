package com.fizzbuzz.project;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {

	@Test
	void isFizz(){	
		assertTrue(FizzBuzz.isFizz(3));
	}
	 /* 
	@Test
	void isBuzz(){
		assertTrue(FizzBuzz.isBuzz(5));
	}

	@Test
	void isFizzBuzz(){
		assertTrue(FizzBuzz.isFizzBuzz(15));
	}

	@Test 
	void isOtherNumbers(){
		assertFalse(FizzBuzz.isFizz(7));
		assertFalse(FizzBuzz.isBuzz(7));
        assertFalse(FizzBuzz.isFizzBuzz(7));
	}
	*/
	@Test 
	void convertFizz(){
		assertEquals("Fizz", FizzBuzz.convert(3));
	}
	/* 
	@Test
	void convertBuzz(){
		assertEquals("Buzz", FizzBuzz.convert(5));
	}

	@Test
	void convertFizzBuzz(){
		assertEquals("FizzBuzz", FizzBuzz.convert(15));
	}

	@Test
	void convertOtherNumbers(){
		assertEquals("7", FizzBuzz.convert(7));
	}
	*/
}