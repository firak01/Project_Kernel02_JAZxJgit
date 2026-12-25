package use.jgit.config;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import use.jgit.config.IWorkspaceProjectJazXJgitZZZ;

public interface IConfigJGIT extends IConfigZZZ, IWorkspaceProjectJazXJgitZZZ{
	
	//#################################################
	//Merke: Die Konstanten sind meist nicht final, damit sie von der konkreten Konfiguration
	//       ueberschrieben werden koennen.
	//       Final sind die fuer den Kernel selbst wichtige Konstanten
	final static String sBRANCH_DEFAULT = "master";
	final static String sBRANCH_ALL = "*";
	final static String sREPOSITORY_REMOTE_ALIAS_DEFAULT = "origin";
	
	
	//Alle JGit-Klassen haben irgendeine Action, die auszuführen ist.
	//Darum Komfortmethoden anbiegen.
	public boolean hasAction(String sAction) throws ExceptionZZZ;
	public String readAction(String sAction) throws ExceptionZZZ;
	public String readActionValue(String sAction) throws ExceptionZZZ;
}
