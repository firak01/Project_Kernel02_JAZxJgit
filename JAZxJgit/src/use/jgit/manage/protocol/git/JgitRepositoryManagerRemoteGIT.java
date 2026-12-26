package use.jgit.manage.protocol.git;

import java.io.File;

import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.SshSessionFactory;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerLocalZZZ;
import use.jgit.AbstractJgitRepositoryManagerRemoteZZZ;
import use.jgit.IJgitRepositoryManagerLocalJGIT;
import use.jgit.IJgitRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;
import use.jgit.start.protocol.ssh.JGitSshConfigZZZ;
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
	
	@Override
	public boolean cloneRepositoryTo(IConfigRepositoryManagerRemoteJGIT objConfig, File objFileDirectory) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{			
			this.setFileDirectory(objFileDirectory);
			bReturn = this.createGit(objConfig);
		}//end main:
		return bReturn;
	}
}
