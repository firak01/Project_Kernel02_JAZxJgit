package use.jgit.manage.protocol.git;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import use.jgit.AbstractJgitRepositoryManagerRemoteZZZ;
import use.jgit.IJgitRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;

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

	@Override
	public boolean cloneRepositoryTo(File obFileDirectory) throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return false;
	}

	
	
}
