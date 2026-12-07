package de.ollie.ucg.yaml;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.ucg.core.model.GeneratorConfiguration;
import de.ollie.ucg.core.model.GeneratorSetting;
import de.ollie.ucg.core.model.GeneratorSetting.GeneratorType;
import de.ollie.ucg.core.model.Property;
import de.ollie.ucg.yaml.model.YamlProperty;
import de.ollie.ucg.yaml.model.configuration.YamlGeneratorConfigurationWrapper;
import de.ollie.ucg.yaml.model.configuration.YamlGeneratorSetting;
import jakarta.inject.Named;
import java.util.List;

@Named
class YamlGeneratorConfigurationToGeneratorConfigurationMapper {

	GeneratorConfiguration map(YamlGeneratorConfigurationWrapper yamlGeneratorConfigurationWrapper) {
		ensure(yamlGeneratorConfigurationWrapper != null, "YAML generator configuration wrapper cannot be null!");
		return new GeneratorConfiguration()
			.setDefaultTargetPath(yamlGeneratorConfigurationWrapper.getDefaultTargetPath())
			.setGeneratorSettings(getGeneratorSettings(yamlGeneratorConfigurationWrapper.getGenerators()))
			.setProperties(getProperties(yamlGeneratorConfigurationWrapper.getProperties()));
	}

	private List<GeneratorSetting> getGeneratorSettings(List<YamlGeneratorSetting> yamlSettings) {
		return yamlSettings.stream().map(this::getSetting).toList();
	}

	private GeneratorSetting getSetting(YamlGeneratorSetting yamlSetting) {
		return new GeneratorSetting()
			.setGenerateWhen(yamlSetting.getGenerateWhen())
			.setGeneratorType(getGeneratorType(yamlSetting.getType()))
			.setLayer(yamlSetting.getLayer())
			.setPackageName(yamlSetting.getPackageName())
			.setProperties(getProperties(yamlSetting.getProperties()))
			.setResourceLoaderClass(yamlSetting.getResourceClassLoader())
			.setSuppressWhen(yamlSetting.getSuppressWhen())
			.setTargetFileName(yamlSetting.getTargetFileName())
			.setTemplateFileName(yamlSetting.getTemplate())
			.setTemplatePath(yamlSetting.getPath())
			.setUnitNameProcessing(yamlSetting.getUnitNameProcessing());
	}

	private GeneratorType getGeneratorType(String name) {
		return GeneratorType.valueOf(name);
	}

	private List<Property> getProperties(List<YamlProperty> yamlProperties) {
		return yamlProperties.stream().map(this::getProperty).toList();
	}

	private Property getProperty(YamlProperty yamlProperty) {
		return new Property().setName(yamlProperty.getName()).setValue(yamlProperty.getValue());
	}
}
