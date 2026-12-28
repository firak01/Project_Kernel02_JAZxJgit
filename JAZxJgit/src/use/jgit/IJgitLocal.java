package use.jgit;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.InitCommand;
import org.eclipse.jgit.transport.CredentialsProvider;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.IConfigJGIT;
import use.jgit.config.IConfigLocalJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;
import use.jgit.config.IConfigStarterRemoteJGIT;

public interface IJgitLocal{
	
	//##################################################
	//... das Projekt, aus dem gestartet wurde (nicht das Repository Projekt, sondern IConfig.getProjectName. Merke: readProjectName ist dann auch des Projekt im GIT Repository)
	public String getProjectStartingName() throws ExceptionZZZ;
	public void setProjectStartingName(String sProjectStartingName) throws ExceptionZZZ;
	
	//... Name des Projekts unterhalb des RepositoryProject. Wird aus der Umgebungsvariaben/Kommandozeile gelesen
	public String getProjectName() throws ExceptionZZZ;
	public void setProjectName(String sProjectName) throws ExceptionZZZ;
	
	//+++ Argumente, ggfs. aus einer Kommandozeilenübergabe
	public String getRepositoryProjectName() throws ExceptionZZZ;
	public void setRepositoryProjectName(String sRepositoryProject) throws ExceptionZZZ;
	
	public String getRepositoryBranch() throws ExceptionZZZ;
	public void setRepositoryBranch(String sRepositoryBranch) throws ExceptionZZZ;
	
	public String getRepositoryLocalBase() throws ExceptionZZZ;
	public void setRepositoryLocalBase(String sRepositoryBaseLocal) throws ExceptionZZZ;

	public String getRepositoryRemoteAlias() throws ExceptionZZZ; //zwar REMOTE, wird aber zum Setzen von den Einträgen in der lokalen config-Datei gebraucht
	public void setRepositoryRemoteAlias(String sRepositoryRemoteAlias) throws ExceptionZZZ;
		
	//+++ Errechnete Werte
	public String getRepositoryLocalTotal() throws ExceptionZZZ;
	public void setRepositoryTotalLocal(String sRepositoryTotalLocal) throws ExceptionZZZ;

	public String getRepositoryTotalRemote() throws ExceptionZZZ; //zwar REMOTE, wird aber zum Setzen von den Einträgen in der lokalen config-Datei gebraucht	
	public void setRepositoryTotalRemote(String sRepositoryTotalRemote) throws ExceptionZZZ;
	
	
	
	//+++ Arbeit mit dem GitObject, etc.
	public boolean createGit() throws ExceptionZZZ;
	public boolean createGit(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	public Git createGitObject() throws ExceptionZZZ;
	public Git createGitObject(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	
	public boolean createGitCustom(InitCommand objInitCommand) throws ExceptionZZZ;
		
	public Git getGitObject() throws ExceptionZZZ;
	public void setGitObject(Git git) throws ExceptionZZZ;
		
	//+++++++++++++++++++++++++++++++++++	
	//+++ sollte eine Konfiguration ohne Konfigurationsobjekt gewünscht sein.
	//    dann muss alles aus den Properties des Objekts selbst ausgelsen werden.
	public boolean configureGit() throws ExceptionZZZ;
	public boolean configureRepositoryLocal() throws ExceptionZZZ;
	
	//+++ Konfiguration mit Konfigurationsobjekt
	public boolean configureGit(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	
	public boolean configureRepositoryCommon(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	public boolean configureRepositoryLocal(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	
	//+++ Zusätzliche Konfiguration, z.B isBareRepository
	//    Diese wird pro Klasse überschreibbar gemacht.
	public boolean configureGitCustom() throws ExceptionZZZ;
	public boolean configureGitCustom(IConfigLocalJGIT objConfig) throws ExceptionZZZ;
	
	

}
