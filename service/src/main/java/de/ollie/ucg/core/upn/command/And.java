package de.ollie.ucg.core.upn.command;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.baselib.util.upn.exception.MissingArgumentExpressionEvaluationException;
import de.ollie.baselib.util.upn.exception.WrongArgumentTypeExpressionEvaluationException;
import de.ollie.baselib.util.upn.impl.model.Command;
import java.util.Map;
import java.util.Stack;

public class And extends Command {

	public static final String TOKEN = "And";

	public And() {
		super(TOKEN);
	}

	@Override
	public Stack<Object> evaluate(Stack<Object> stack, Map<String, Object> valueStore) {
		ensure(stack.size() > 1, new MissingArgumentExpressionEvaluationException(2, this));
		ensure(
			stack.peek() instanceof Boolean,
			new WrongArgumentTypeExpressionEvaluationException(1, this, Boolean.class, stack.peek().getClass())
		);
		Boolean b0 = (Boolean) stack.pop();
		ensure(
			stack.peek() instanceof Boolean,
			new WrongArgumentTypeExpressionEvaluationException(1, this, Boolean.class, stack.peek().getClass())
		);
		Boolean b1 = (Boolean) stack.pop();
		stack.push(b0.booleanValue() && b1.booleanValue());
		return stack;
	}
}
