package use.jgit;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;

public interface IJgitRepositoryManagerZZZ {
	//GETTER / SETTER
	public String getRepositoryProjectName() throws ExceptionZZZ;
	
	public boolean isRepositoryBare() throws ExceptionZZZ;
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ;

	//KONFIGURATION
	//... s. erbende Interfaces ...Local, bzw. ...Remote
	//wird also in dem Interface IJgitRepositoryManagerLocalJGIT definiert, bzw. ...RemoteJGIT
	//public boolean configureGit(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ;
	//public boolean configureGitCustom(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ;
	
	//METHODEN
	//... s. erbende Interfaces ...Local, bzw. ...Remote
	//wird also in dem Interface IJgitRepositoryManagerLocalJGIT definiert, bzw. ...RemoteJGIT
	//public boolean cloneRepositoryTo(IConfigRepositoryManagerLocalJGIT objConfig, File obFileDirectory) throws ExceptionZZZ;
	public boolean cloneRepositoryTo(File obFileDirectory) throws ExceptionZZZ;		
}
