package use.jgit;

import org.eclipse.jgit.api.InitCommand;
import org.eclipse.jgit.transport.CredentialsProvider;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigStarterLocalJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;

public interface IJgitAuthentificated  extends IJgitLocal{
	
	//+++ Arbeit mit dem GitObject, etc.	
	public CredentialsProvider getCredentialsProviderObject() throws ExceptionZZZ;
	public void setCredentialsProviderObject(CredentialsProvider objCredentialsProvider) throws ExceptionZZZ;	
	
	public void setPersonalAccessToken(String sPat) throws ExceptionZZZ;
	public String getPersonalAccessToken() throws ExceptionZZZ;
			
	//+++ Per Argument übergebene Werte	
	public String getRepositoryRemoteHost() throws ExceptionZZZ;
	public void setRepositoryRemoteHost(String sRepositoryRemoteHost) throws ExceptionZZZ;
	
	public String getRepositoryRemoteAccount() throws ExceptionZZZ;
	public void setRepositoryRemoteAccount(String sRepositoryRemoteAccount) throws ExceptionZZZ;
	
	public String getConnectionType() throws ExceptionZZZ;
	public void setConnectionType(String sConnectionType) throws ExceptionZZZ;
	

	
	//+++ Konfiguration mit Konfigurationsobjekt
	public boolean configureGit(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ;
	
	public boolean configureRepositoryLocal(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ;
	public boolean configureRepositoryCommon(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ;
	
	//+++ Zusätzliche Konfiguration, z.B isBareRepository
	//    Diese wird pro Klasse überschreibbar gemacht.
	public boolean configureGitCustom(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ;	
}
