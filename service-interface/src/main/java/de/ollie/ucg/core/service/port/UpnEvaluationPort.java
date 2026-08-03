package de.ollie.ucg.core.service.port;

import de.ollie.ucg.core.model.PropertyOwner;
import java.util.Stack;

public interface UpnEvaluationPort {
	Stack<Object> evaluate(String expression, PropertyOwner propertyOwner);
}
