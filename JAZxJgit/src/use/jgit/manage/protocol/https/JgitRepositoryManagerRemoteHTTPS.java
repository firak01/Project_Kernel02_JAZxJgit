package use.jgit.manage.protocol.https;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerLocalZZZ;
import use.jgit.AbstractJgitRepositoryManagerRemoteZZZ;
import use.jgit.IJgitRepositoryManagerLocalJGIT;
import use.jgit.IJgitRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.util.JgitUtilGIT;
import use.jgit.util.JgitUtilHTTPS;

public class JgitRepositoryManagerRemoteHTTPS extends AbstractJgitRepositoryManagerRemoteZZZ implements IJgitRepositoryManagerRemoteJGIT{
	public static final String sPROTOCOL="https";
	
	public JgitRepositoryManagerRemoteHTTPS() throws ExceptionZZZ{
		super();
	}
	
	public JgitRepositoryManagerRemoteHTTPS(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ {
		super();
		this.setConfiguration(objConfig);
	}
}
