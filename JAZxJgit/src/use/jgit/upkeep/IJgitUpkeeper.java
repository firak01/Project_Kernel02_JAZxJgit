package use.jgit.upkeep;

import org.eclipse.jgit.api.Git;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigUpkeeperJGIT;

public interface IJgitUpkeeper {
	
	//#### Sicherstellen, dass das gewünschte Protokol in dem lokalen Repository steht.
	public boolean ensureConnectionTypeit(IConfigUpkeeperJGIT objConfig, String sConnectionTypeIn) throws ExceptionZZZ;
	public boolean ensureConnectionType(Git git, String sConnectionTypeIn) throws ExceptionZZZ;
}
