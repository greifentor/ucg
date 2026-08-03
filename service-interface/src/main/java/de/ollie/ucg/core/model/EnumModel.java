package de.ollie.ucg.core.model;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import lombok.Generated;
import lombok.ToString;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Data
@Generated
@ToString
public class EnumModel implements NameOwner, PropertyOwner {

	private String name;
	private List<String> identifiers = new ArrayList<>();
	private List<Property> properties = new ArrayList<>();
}
