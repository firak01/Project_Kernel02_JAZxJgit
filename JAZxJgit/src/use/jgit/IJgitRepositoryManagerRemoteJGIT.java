package use.jgit;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;

public interface IJgitRepositoryManagerRemoteJGIT extends IJgitRepositoryManagerZZZ{
	
	//KONFIGURATION
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote
	public boolean configureGit(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	public boolean configureGitCustom(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	
	//METHODEN
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote		
	public boolean cloneRepositoryTo(IConfigRepositoryManagerRemoteJGIT objConfig, File obFileDirectory) throws ExceptionZZZ;
}
