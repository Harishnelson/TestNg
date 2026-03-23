package com.amazon.stepDefinition;

import org.testng.annotations.ITestAnnotation;
import org.testng.internal.annotations.IAnnotationTransformer;

import com.github.dockerjava.transport.DockerHttpClient.Request.Method;

public class Transform implements IAnnotationTransformer{
	
	public void Transform(ITestAnnotation c, Class TestClass , Method TestMethod) {
	
		c.setRetryAnalyzer(retry.class);
	}

}
