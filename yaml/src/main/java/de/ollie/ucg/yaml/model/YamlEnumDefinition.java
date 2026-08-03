package de.ollie.ucg.yaml.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Generated
@NoArgsConstructor
public class YamlEnumDefinition {

	private String name;

	@JsonProperty("identifiers")
	private List<String> identifiers;

	@JsonProperty("properties")
	private List<YamlProperty> properties;
}
