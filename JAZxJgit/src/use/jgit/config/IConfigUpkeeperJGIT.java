package use.jgit.config;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import basic.zKernel.IKernelConfigZZZ;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.start.protocol.ssh.JgitStarterSSH;

public interface IConfigUpkeeperJGIT extends IConfigJGIT{//IConfigStarterLocalJGIT{

	//#####################################################################
	//####### Konfiguration der Argumgentuebergabe von aussen an das Program (s. GetOptZZZ).
	//Merke1: Ein Doppelpunkt bedeutet "es folgt ein Wert". 
	//        Moeglich ist auch ein Pipe "|" nachfolgend. D.h. es gibt dazu keinen Wert.
	//        Entsprechend wird ein Wert ohne "|" gesehen.
	//Merke2: Es ist auch moeglich Argumente mit mehr als 2 Zeichen zu definieren.
	//final static String sPATTERN4GIT_RESOLVER_DEFAULT="help|?|printLevel:status|commit|searchConflictFiles:searchConflictFilesByScan:searchConflictFilesMarked|searchConflictFilesDeleted|resolveConflict:resolveSearchedConflict:resolveConflictByScanner:resolveSearchedConflictDeleted|resolveSearchedConflictMarked|resolveSearchedConflictMarkedCommit|rl:project:filepath:comment.";
	
	//Merke: 20261219: Das Protokoll wird nun als Wert übergeben. Damit kann von der Architektur her diese Action beliebig kombiniert werden.
	//final static String sPATTERN4GIT_UPKEEPER_DEFAULT=IKernelConfigZZZ.sPATTERN4CONFIG_DEFAULT + "rl:project:"  + JgitStarterSSH.sPROTOCOL +"|" + JgitStarterHTTPS.sPROTOCOL + "|" + JgitStarterGIT.sPROTOCOL +"|" +"ensureConnectionType|"; 
	final static String sPATTERN4GIT_UPKEEPER_DEFAULT=IKernelConfigZZZ.sPATTERN4CONFIG_DEFAULT + "rl:project:ensureConnectionType:";
	                                                //Aktionen;
													//rl       = Pfad zum lokalen repository
													//project  = Name des Projekts... gleich Verzeichnis unterhalb des lokalen Repositories
													//ensureConnectionType = Name des neuen ConnectionType, entweder JgitStarterSSH.sPROTOCOL, JgitStarterHTTPS.sPROTOCOL oder JgitStarterGIT.sPROTOCOL
	
													//Merke: sPATTERN4FLAG_DEFAULT besteht aus
	                                              	//z = Flags, die dann JSON aehnlich uebergeben werden
													//zlocal = Lokale Flags, die dann JSON aehnlich uebergeben werden
	final static String sPATTERN_DEFAULT= sPATTERN4GIT_UPKEEPER_DEFAULT + IKernelConfigZZZ.sPATTERN4FLAG_DEFAULT;
	final static String sFLAGZ_DEFAULT="{}";      //leerer JSON aehnlicher String für zu setztende Flags, z.B. gefuellt {"DEBUGUI_PANELLABEL_ON":true}
	
	//##################################
	//Auslesen von Argumenten aus der Kommandozeile
	//TODOGOON20261215;
	//Problem: gleiche wie IConfigWithAuthentificationJGIT "REDUNDANZ"!!!
	//Es müsste also so etwas wie IConfigWithAUthentficateion extends IConfigWithConnectionType extends IConfigSTarterLocal 
	//                            als Vererbungshierarchie aufgebaut werden.
	public String getConnectionTypeEnsuredDefault() throws ExceptionZZZ;
	public String readConnectionTypeEnsured() throws ExceptionZZZ;	
	
	public boolean isConnectionTypeEnsuredSSH() throws ExceptionZZZ;
	public boolean isConnectionTypeEnsuredHTTPS() throws ExceptionZZZ;
	public boolean isConnectionTypeEnsuredGIT() throws ExceptionZZZ;
	
	public String readActionEnsureConnectionType() throws ExceptionZZZ;
	
}
