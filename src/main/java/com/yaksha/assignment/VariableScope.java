package com.yaksha.assignment;

public class VariableScope {

	public static void main(String[] args) {
		// **Demonstrating Variable Scope**

		// Task 1: Calling a method that demonstrates local variable scope
		demonstrateLocalVariableScope();

		// Task 2: Calling a method that demonstrates method parameter scope
		int parameterResult = demonstrateMethodParameterScope(10);
		System.out.println("Method parameter result: " + parameterResult);

		// Task 3: Calling a method that demonstrates instance variable scope
		VariableScope instance = new VariableScope();
		instance.demonstrateInstanceVariableScope();

		// Task 4: Calling a method that demonstrates class variable (static) scope
		VariableScope.demonstrateClassVariableScope();
	}

	// **Demonstrating Local Variable Scope**
	public static void demonstrateLocalVariableScope() {
		int localVariable = 100; // Local variable
		System.out.println("Local variable inside method: " + localVariable);
	}

	// **Demonstrating Method Parameter Scope**
	public static int demonstrateMethodParameterScope(int input) {
		return input * 2; // Local parameter scope
	}

	// **Demonstrating Instance Variable Scope**
	private int instanceVariable = 50; // Instance variable

	public void demonstrateInstanceVariableScope() {
		System.out.println("Instance variable: " + instanceVariable);
	}

	// **Demonstrating Class Variable (Static) Scope**
	private static int classVariable = 200; // Static variable

	public static void demonstrateClassVariableScope() {
		System.out.println("Class (static) variable: " + classVariable);
	}
}
