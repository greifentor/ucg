package de.ollie.ucg.core.service;

import de.ollie.ucg.core.model.GeneratorSetting;
import de.ollie.ucg.core.model.PropertyOwner;

public interface GeneratorExpressionEvaluationService {
	boolean suppressGeneratorForPropertyOwner(PropertyOwner propertyOwner, GeneratorSetting generatorSetting);
}
