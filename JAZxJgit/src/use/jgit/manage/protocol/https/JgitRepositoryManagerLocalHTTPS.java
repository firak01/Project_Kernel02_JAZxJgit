package use.jgit.manage.protocol.https;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerLocalZZZ;
import use.jgit.IJgitRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.util.JgitUtilGIT;
import use.jgit.util.JgitUtilHTTPS;

public class JgitRepositoryManagerLocalHTTPS extends AbstractJgitRepositoryManagerLocalZZZ implements IJgitRepositoryManagerLocalJGIT{
	public static final String sPROTOCOL="https";
	
	public JgitRepositoryManagerLocalHTTPS() throws ExceptionZZZ{
		super();
	}
	
	public JgitRepositoryManagerLocalHTTPS(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ {
		super();
		this.setConfiguration(objConfig);
	}
}
