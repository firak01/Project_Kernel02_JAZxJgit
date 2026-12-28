package use.jgit;

import java.io.File;

import org.eclipse.jgit.transport.CredentialsProvider;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;

public interface IJgitRepositoryManagerRemoteJGIT extends IJgitRepositoryManagerZZZ{
	
	public File getFileDirectory() throws ExceptionZZZ;
	public void setFileDirectory(File objFileDirectory) throws ExceptionZZZ;
	
//	public String getRepositoryRemoteUrl() throws ExceptionZZZ;
//	public void setRepositoryRemoteUrl(String sUrl) throws ExceptionZZZ;
	
	public String computeRepositoryTotalRemote() throws ExceptionZZZ;
	
	//KONFIGURATION
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote
	public boolean configureGit(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	public boolean configureGitCustom(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	public boolean configureRepositoryLocal(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	public boolean configureRepositoryRemote(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;	
	

	//METHODEN
	//analog zu den Starter-Klassen, diesen Namen gewählt. Hier muss aber das Git Repository für das GIT-Object erst noch nach lokal gecloned werden
	public boolean createGit() throws ExceptionZZZ;
	public boolean createGit(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ;
	
	//... s. unterschiedlich in Interfaces ...Local, bzw. ...Remote		
	public boolean cloneRepositoryTo(IConfigRepositoryManagerRemoteJGIT objConfig, File obFileDirectory) throws ExceptionZZZ;	
}
