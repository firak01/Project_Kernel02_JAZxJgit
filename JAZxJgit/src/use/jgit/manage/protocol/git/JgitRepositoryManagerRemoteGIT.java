package use.jgit.manage.protocol.git;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerLocalZZZ;
import use.jgit.AbstractJgitRepositoryManagerRemoteZZZ;
import use.jgit.IJgitRepositoryManagerLocalJGIT;
import use.jgit.IJgitRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.util.JgitUtilGIT;

public class JgitRepositoryManagerRemoteGIT extends AbstractJgitRepositoryManagerRemoteZZZ implements IJgitRepositoryManagerRemoteJGIT{
	public static final String sPROTOCOL="git";
	
	public JgitRepositoryManagerRemoteGIT() throws ExceptionZZZ{
		super();
	}
	
	public JgitRepositoryManagerRemoteGIT(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ {
		super();
		this.setConfiguration(objConfig);
	}
}
