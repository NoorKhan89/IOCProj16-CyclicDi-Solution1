package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("b1")
public class B {

	@Autowired
	private A a;


	public B()
	{
		
		System.out.println("B:: 0 - param contructor");
	}
	
	@Autowired
	public void setA(A a)
	{
		System.out.print("A .setB()");
	}
	
	@Override
	public String toString() {
		return "B [a= B object of data]";
	}
}
