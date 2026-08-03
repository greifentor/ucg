package de.ollie.ucg.core.service.impl;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.ucg.core.model.ClassModel;
import de.ollie.ucg.core.model.EnumModel;
import de.ollie.ucg.core.model.GenerationResult;
import de.ollie.ucg.core.model.GeneratorConfiguration;
import de.ollie.ucg.core.model.GeneratorSetting;
import de.ollie.ucg.core.model.GeneratorSetting.GeneratorType;
import de.ollie.ucg.core.model.Model;
import de.ollie.ucg.core.model.PropertyOwner;
import de.ollie.ucg.core.model.Report;
import de.ollie.ucg.core.service.CodeGeneratorService;
import de.ollie.ucg.core.service.GeneratorExpressionEvaluationService;
import de.ollie.ucg.core.service.port.TemplateProcessorPort;
import jakarta.inject.Named;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
public class CodeGeneratorServiceImpl implements CodeGeneratorService {

	private final GeneratorExpressionEvaluationService generatorExpressionEvaluationService;
	private final ReportFactory reportFactory;
	private final TemplateProcessorPort templateProcessorPort;

	@Override
	public Report generate(Model model, GeneratorConfiguration configuration, CodeGeneratorServiceObserver observer) {
		ensure(model != null, "model cannot be null!");
		ensure(observer != null, "observer cannot be null!");
		Report report = reportFactory.create();
		for (GeneratorSetting cs : configuration.getGeneratorSettings()) {
			if (cs.getGeneratorType() == GeneratorType.CLASS) {
				for (ClassModel classModel : model.getClasses()) {
					if (
						!generatorExpressionEvaluationService.suppressGeneratorForPropertyOwner(classModel, cs) &&
						!isLayerToIgnore(classModel, cs)
					) {
						GenerationResult generationResult = templateProcessorPort.process(configuration, cs, model, classModel);
						observer.codeGenerated(generationResult, cs, configuration);
					}
				}
			} else if (cs.getGeneratorType() == GeneratorType.ENUM) {
				for (EnumModel enumModel : model.getEnums()) {
					if (
						!generatorExpressionEvaluationService.suppressGeneratorForPropertyOwner(enumModel, cs) &&
						!isLayerToIgnore(enumModel, cs)
					) {
						GenerationResult generationResult = templateProcessorPort.process(configuration, cs, model, enumModel);
						observer.codeGenerated(generationResult, cs, configuration);
					}
				}
			} else if (cs.getGeneratorType() == GeneratorType.MODEL) {
				GenerationResult generationResult = templateProcessorPort.process(configuration, cs, model);
				observer.codeGenerated(generationResult, cs, configuration);
			}
		}
		return report;
	}

	private boolean isLayerToIgnore(PropertyOwner propertyOwner, GeneratorSetting generatorSetting) {
		return propertyOwner
			.findPropertyValue("ignore-layers")
			.map(v -> v.contains(generatorSetting.getLayer()))
			.orElse(false);
	}
}
