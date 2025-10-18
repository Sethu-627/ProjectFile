package org.test;

public class ClassA {
	public static void main(String[] args) {
		BrokenLink b = BrokenLink.method();
		System.out.println(System.identityHashCode(b));
//		b.brokenLinks();
	}

}
