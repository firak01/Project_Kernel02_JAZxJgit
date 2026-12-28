package use.jgit.manage.protocol.git;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerLocalZZZ;
import use.jgit.IJgitRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.config.IConfigLocalJGIT;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.util.JgitUtilGIT;

public class JgitRepositoryManagerLocalGIT extends AbstractJgitRepositoryManagerLocalZZZ implements IJgitRepositoryManagerLocalJGIT{
	public static final String sPROTOCOL="git";
	
	public JgitRepositoryManagerLocalGIT() throws ExceptionZZZ{
		super();
	}
	
	public JgitRepositoryManagerLocalGIT(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ {
		super();
		this.setConfiguration(objConfig);
	}

	

	
}
