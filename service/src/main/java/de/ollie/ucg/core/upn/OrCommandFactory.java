package de.ollie.ucg.core.upn;

import de.ollie.baselib.util.upn.CommandFactory;
import de.ollie.ucg.core.upn.command.And;
import jakarta.inject.Named;

@Named
class OrCommandFactory implements CommandFactory<And> {

	@Override
	public And create() {
		return new And();
	}
}
