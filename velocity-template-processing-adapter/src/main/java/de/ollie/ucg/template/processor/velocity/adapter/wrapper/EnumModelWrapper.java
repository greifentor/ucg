package de.ollie.ucg.template.processor.velocity.adapter.wrapper;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.baselib.util.NameSeparator;
import de.ollie.ucg.core.model.EnumModel;
import de.ollie.ucg.core.model.Model;
import de.ollie.ucg.core.model.Property;
import java.util.List;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EnumModelWrapper {

	private static final String MSG_NAME_IS_NULL = "name cannot be null!";

	@NonNull
	private final EnumModel enumModel;

	@NonNull
	private final Model model;

	public List<String> getIdentifiers() {
		return enumModel.getIdentifiers();
	}

	public List<PropertyWrapper> getPropertiesWithName(String name) {
		ensure(name != null, MSG_NAME_IS_NULL);
		return enumModel.getProperties() == null
			? List.of()
			: enumModel
				.getProperties()
				.stream()
				.filter(p -> name.equals(p.getName()))
				.map(p -> new PropertyWrapper(p.getName(), "" + p.getValue()))
				.toList();
	}

	public boolean hasPropertyWithName(String name) {
		ensure(name != null, MSG_NAME_IS_NULL);
		return (
			enumModel.getProperties() != null && enumModel.getProperties().stream().anyMatch(p -> p.getName().equals(name))
		);
	}

	public List<Property> getAllPropertiesByName(String name) {
		ensure(name != null, MSG_NAME_IS_NULL);
		return enumModel.getProperties() == null
			? List.of()
			: enumModel.getProperties().stream().filter(p -> p.getName().equals(name)).toList();
	}

	public String getName() {
		return enumModel.getName();
	}

	public String getNameCamelCase() {
		return toCamelCase(getName());
	}

	public String getCamelCaseNameSeparated(String separator) {
		return NameSeparator.INSTANCE.getNameSeparated(getNameCamelCase(), separator);
	}

	public String toCamelCase(String s) {
		return s.length() < 2 ? s.toUpperCase() : s.substring(0, 1).toUpperCase() + s.substring(1);
	}
}
