package de.ollie.ucg.core.upn;

import de.ollie.baselib.util.upn.CommandFactory;
import de.ollie.ucg.core.upn.command.DropLastIfTrue;
import jakarta.inject.Named;

@Named
class DropNextIfTrueCommandFactory implements CommandFactory<DropLastIfTrue> {

	@Override
	public DropLastIfTrue create() {
		return new DropLastIfTrue();
	}
}
