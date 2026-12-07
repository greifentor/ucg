package de.ollie.ucg.core.upn.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import de.ollie.ucg.core.model.ClassModel;
import de.ollie.ucg.core.service.port.UpnEvaluationPort;
import jakarta.inject.Inject;
import java.util.Stack;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DropLastIfTrueITest {

	private static final String ONE = "one";
	private static final String TWO = "two";

	@Inject
	private UpnEvaluationPort upnEvaluationPort;

	@Test
	void returnsNextString_whenDropNextIfTrueExpressionIsEvaluatedAsFalse() {
		// Prepare
		ClassModel classModel = new ClassModel();
		String expression = ONE + " " + TWO + " false " + DropLastIfTrue.TOKEN;
		// Run
		Stack<Object> stack = upnEvaluationPort.evaluate(expression, classModel);
		// Check
		assertEquals(ONE, stack.pop());
		assertTrue(stack.empty());
	}

	@Test
	void returnsSecondString_whenDropNextIfTrueExpressionIsEvaluatedAsTrue() {
		// Prepare
		ClassModel classModel = new ClassModel();
		String expression = ONE + " " + TWO + " true " + DropLastIfTrue.TOKEN;
		// Run
		Stack<Object> stack = upnEvaluationPort.evaluate(expression, classModel);
		// Check
		assertEquals(TWO, stack.pop());
		assertTrue(stack.empty());
	}
}
