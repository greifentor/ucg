package de.ollie.ucg.core.upn.command;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.baselib.util.upn.exception.MissingArgumentExpressionEvaluationException;
import de.ollie.baselib.util.upn.exception.WrongArgumentTypeExpressionEvaluationException;
import de.ollie.baselib.util.upn.impl.model.Command;
import java.util.Map;
import java.util.Stack;

public class DropLastIfTrue extends Command {

	public static final String TOKEN = "DropLastIfTrue";

	public DropLastIfTrue() {
		super(TOKEN);
	}

	@Override
	public Stack<Object> evaluate(Stack<Object> stack, Map<String, Object> valueStore) {
		ensure(stack != null, "stack cannot be null");
		ensure(stack.size() > 2, new MissingArgumentExpressionEvaluationException(3, this));
		ensure(valueStore != null, "value store cannot be null");
		ensure(
			stack.peek() instanceof Boolean,
			new WrongArgumentTypeExpressionEvaluationException(1, this, Boolean.class, stack.peek().getClass())
		);
		Boolean b = (Boolean) stack.pop();
		Object last = stack.pop();
		if (Boolean.TRUE.equals(b)) {
			stack.pop();
			stack.push(last);
		}
		return stack;
	}
}
