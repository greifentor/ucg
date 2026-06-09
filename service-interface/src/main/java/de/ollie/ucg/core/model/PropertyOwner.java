package de.ollie.ucg.core.model;

import static de.ollie.baselib.util.Check.ensure;

import java.util.List;
import java.util.Optional;

public interface PropertyOwner {
	List<Property> getProperties();

	default Optional<String> findPropertyValue(String propertyName) {
		ensure(propertyName != null, "property name cannot be null!");
		return getProperties() == null
			? Optional.empty()
			: getProperties().stream().filter(p -> propertyName.equals(p.getName())).map(Property::getValue).findFirst();
	}

	default boolean hasPropertyWithValue(String name, String value) {
		ensure(name != null, "name cannot be null!");
		return (getProperties() == null) || getProperties().isEmpty()
			? false
			: getProperties()
				.stream()
				.filter(p -> name.equals(p.getName()))
				.anyMatch(p -> (value != null) && (value.equals(p.getValue())));
	}

	default boolean hasPropertyWithValueStartsWith(String name, String value) {
		ensure(name != null, "name cannot be null!");
		return (getProperties() == null) || getProperties().isEmpty()
			? false
			: getProperties()
				.stream()
				.map(p -> {
					System.out.println(name + " == " + p.getName());
					return p;
				})
				.filter(p -> name.equals(p.getName()))
				.map(p -> {
					System.out.println(value + " == " + p.getValue());
					return p;
				})
				.anyMatch(p -> (value != null) && (value.startsWith(p.getValue())));
	}

	default boolean hasPropertyWithName(String name) {
		ensure(name != null, "name cannot be null!");
		return (getProperties() == null) || getProperties().isEmpty()
			? false
			: getProperties().stream().anyMatch(p -> name.equals(p.getName()));
	}
}
