package de.ollie.ucg.core.upn;

import de.ollie.baselib.util.upn.CommandFactory;
import de.ollie.ucg.core.upn.command.Or;
import jakarta.inject.Named;

@Named
class AndCommandFactory implements CommandFactory<Or> {

	@Override
	public Or create() {
		return new Or();
	}
}
