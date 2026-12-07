package de.ollie.ucg.core.upn.command;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import de.ollie.baselib.util.upn.exception.MissingArgumentExpressionEvaluationException;
import java.util.Map;
import java.util.Stack;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DropLastIfTrueTest {

	@Mock
	private Stack<Object> stack;

	@InjectMocks
	private DropLastIfTrue unitUnderTest;

	@Nested
	class evaluate_StackObject_MapStringObject {

		@Test
		void throwsAnException_passingANullValueAsStack() {
			assertThrows(IllegalArgumentException.class, () -> unitUnderTest.evaluate(null, Map.of()));
		}

		@Test
		void throwsAnException_passingAStack_withLessThan3Elements() {
			// Prepare
			when(stack.size()).thenReturn(2);
			// Run & Check
			assertThrows(MissingArgumentExpressionEvaluationException.class, () -> unitUnderTest.evaluate(stack, Map.of()));
		}

		@Test
		void throwsAnException_passingANullValueAsValueStore() {
			// Prepare
			when(stack.size()).thenReturn(3);
			// Run & Check
			assertThrows(IllegalArgumentException.class, () -> unitUnderTest.evaluate(stack, null));
		}
	}
}
