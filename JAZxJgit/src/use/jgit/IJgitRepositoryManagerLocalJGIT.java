package use.jgit;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;

public interface IJgitRepositoryManagerLocalJGIT extends IJgitRepositoryManagerZZZ{
	
	//KONFIGURATION
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote
	public boolean configureGit(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ;
	public boolean configureGitCustom(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ;
	
	//METHODEN
	//bisher nicht notwendind, das Lokale Repo ist ja vorhanden im Dateisystem, daher kommt man einfach an das Git-Objekt.
	//public String computeRepositoryTotalLocal	
	
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote		
	public boolean cloneRepositoryTo(IConfigRepositoryManagerLocalJGIT objConfig, File obFileDirectory) throws ExceptionZZZ;
}
