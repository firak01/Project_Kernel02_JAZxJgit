package use.jgit.manage.protocol.https;

import java.io.File;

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
	
	@Override
	public boolean cloneRepositoryTo(IConfigRepositoryManagerRemoteJGIT objConfig, File obFileDirectory) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			
		
		//TODOGOON20261225;//Ausformulieren 
		/*
		 String sRemoteUrl = "git@github.com:firak01/Projekt_Kernel02_JAZDummy.git";

		Git git = Git.cloneRepository()
        .setURI(sRemoteUrl)
        .setDirectory(new File("C:/temp/JAZDummy"))
        .call();
		 */
			
			//String sUrlRemote = objConfig.read
			
			bReturn = true;
		}//end main:
		return bReturn;
	}

	@Override
	public boolean cloneRepositoryTo(File obFileDirectory) throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return false;
	}
}
