package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;

public class AutoGrader {

	// Test if the code correctly implements variable scope
	public boolean testVariableScope(String filePath) throws IOException {
		System.out.println("Starting testVariableScope with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and calls of specific methods
		boolean hasDemonstrateLocalVariableScope = false;
		boolean hasDemonstrateMethodParameterScope = false;
		boolean hasDemonstrateInstanceVariableScope = false;
		boolean hasDemonstrateClassVariableScope = false;

		boolean calledDemonstrateLocalVariableScope = false;
		boolean calledDemonstrateMethodParameterScope = false;
		boolean calledDemonstrateInstanceVariableScope = false;
		boolean calledDemonstrateClassVariableScope = false;

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			// Check for presence of methods
			if (methodName.equals("demonstrateLocalVariableScope")) {
				hasDemonstrateLocalVariableScope = true;
			} else if (methodName.equals("demonstrateMethodParameterScope")) {
				hasDemonstrateMethodParameterScope = true;
			} else if (methodName.equals("demonstrateInstanceVariableScope")) {
				hasDemonstrateInstanceVariableScope = true;
			} else if (methodName.equals("demonstrateClassVariableScope")) {
				hasDemonstrateClassVariableScope = true;
			}
		}

		// Check for method calls
		for (MethodCallExpr methodCall : cu.findAll(MethodCallExpr.class)) {
			String methodName = methodCall.getNameAsString();
			if (methodName.equals("demonstrateLocalVariableScope")) {
				calledDemonstrateLocalVariableScope = true;
			} else if (methodName.equals("demonstrateMethodParameterScope")) {
				calledDemonstrateMethodParameterScope = true;
			} else if (methodName.equals("demonstrateInstanceVariableScope")) {
				calledDemonstrateInstanceVariableScope = true;
			} else if (methodName.equals("demonstrateClassVariableScope")) {
				calledDemonstrateClassVariableScope = true;
			}
		}

		// Log method presence and calls
		System.out.println("Method 'demonstrateLocalVariableScope' is "
				+ (hasDemonstrateLocalVariableScope ? "present" : "NOT present"));
		System.out.println("Method 'demonstrateMethodParameterScope' is "
				+ (hasDemonstrateMethodParameterScope ? "present" : "NOT present"));
		System.out.println("Method 'demonstrateInstanceVariableScope' is "
				+ (hasDemonstrateInstanceVariableScope ? "present" : "NOT present"));
		System.out.println("Method 'demonstrateClassVariableScope' is "
				+ (hasDemonstrateClassVariableScope ? "present" : "NOT present"));

		System.out.println("Method 'demonstrateLocalVariableScope' is "
				+ (calledDemonstrateLocalVariableScope ? "called" : "NOT called"));
		System.out.println("Method 'demonstrateMethodParameterScope' is "
				+ (calledDemonstrateMethodParameterScope ? "called" : "NOT called"));
		System.out.println("Method 'demonstrateInstanceVariableScope' is "
				+ (calledDemonstrateInstanceVariableScope ? "called" : "NOT called"));
		System.out.println("Method 'demonstrateClassVariableScope' is "
				+ (calledDemonstrateClassVariableScope ? "called" : "NOT called"));

		// Final result
		boolean result = hasDemonstrateLocalVariableScope && calledDemonstrateLocalVariableScope
				&& hasDemonstrateMethodParameterScope && calledDemonstrateMethodParameterScope
				&& hasDemonstrateInstanceVariableScope && calledDemonstrateInstanceVariableScope
				&& hasDemonstrateClassVariableScope && calledDemonstrateClassVariableScope;

		System.out.println("Test result: " + result);
		return result;
	}
}
