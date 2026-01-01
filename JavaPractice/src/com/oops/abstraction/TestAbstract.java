package com.oops.abstraction;

public abstract class TestAbstract implements TestIn1{
	TestAbstract(){
		System.out.println("no-arg constructor from TestAbstract");
	}
	void hello() {
		System.out.println("Hello ");
	}
	@Override
	public void method1() {
	}

	@Override
	public void method2() {
	}

	@Override
	public void method3() {
	}

	@Override
	public void method4() {
		
	}

	@Override
	public void method5() {}

	@Override
	public void method6() {}

	@Override
	public void method7() {
}

	@Override
	public void method8() {
	}

	@Override
	public void method9() {
	
	}

	public abstract void method10();
	
}
