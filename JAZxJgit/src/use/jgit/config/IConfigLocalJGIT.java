package use.jgit.config;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import basic.zKernel.IKernelConfigZZZ;

public interface IConfigLocalJGIT extends IConfigJGIT{
	//##################################
	//Auslesen von Argumenten aus der Kommandozeile
	
	//#####################################################################
	//Methoden, die vom Resolver, den Startern und dem Upkeeper verwendet werden
		
	//das lokale Repository-Verzeichnis
	public String readRepositoryLocalBaseDirectory() throws ExceptionZZZ;
	public String getRepositoryLocalBaseStringDefault() throws ExceptionZZZ;
	public File getRepositoryLocalBaseDirectoryDefault() throws ExceptionZZZ;
	
	//... daran kommt dann noch das Projektverzeichnis
	//public String getRepositoryProjectNameDefault() throws ExceptionZZZ;
	public String readRepositoryProjectName() throws ExceptionZZZ;
		
	//... der zu verwendende Branch. Falls nicht gesetzt werden im Standard alle Branches genommen.
	public String getRepositoryBranchDefault() throws ExceptionZZZ;
	public String getRepositoryBranchAll() throws ExceptionZZZ;
	public String readRepositoryBranch() throws ExceptionZZZ;
	
	//Verwende das ueber diesen Alias definerte remote Repository
	public String readRepositoryRemoteAlias() throws ExceptionZZZ;
	public String getRepositoryRemoteAliasDefault() throws ExceptionZZZ;

	
}
