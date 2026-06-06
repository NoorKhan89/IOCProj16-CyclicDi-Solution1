package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("a1")
public class A {
	
//	@Autowired
	
	private B b;


public A()
{
	
	System.out.println("A :: 0 - param constructor");
}

@Autowired
public void setA(B b)
{
	this.b =b;
	
	System.out.println("B .setA()");
}
	@Override
	public String toString() {
		return "A [b= A object of data]";
	}
}
