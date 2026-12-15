package use.jgit.config;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import basic.zKernel.IKernelConfigZZZ;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.start.protocol.ssh.JgitStarterSSH;

public interface IConfigUpkeeperJGIT extends IConfigStarterLocalJGIT{

	//#####################################################################
	//####### Konfiguration der Argumgentuebergabe von aussen an das Program (s. GetOptZZZ).
	//Merke1: Ein Doppelpunkt bedeutet "es folgt ein Wert". 
	//        Moeglich ist auch ein Pipe "|" nachfolgend. D.h. es gibt dazu keinen Wert.
	//        Entsprechend wird ein Wert ohne "|" gesehen.
	//Merke2: Es ist auch moeglich Argumente mit mehr als 2 Zeichen zu definieren.
	//final static String sPATTERN4GIT_RESOLVER_DEFAULT="help|?|printLevel:status|commit|searchConflictFiles:searchConflictFilesByScan:searchConflictFilesMarked|searchConflictFilesDeleted|resolveConflict:resolveSearchedConflict:resolveConflictByScanner:resolveSearchedConflictDeleted|resolveSearchedConflictMarked|resolveSearchedConflictMarkedCommit|rl:project:filepath:comment.";
	final static String sPATTERN4GIT_UPKEEPER_DEFAULT=IKernelConfigZZZ.sPATTERN4CONFIG_DEFAULT + "rl:project:"  + JgitStarterSSH.sPROTOCOL +"|" + JgitStarterHTTPS.sPROTOCOL + "|" + JgitStarterGIT.sPROTOCOL +"|" +"ensureConnectionType|"; 
	                                                //Aktionen;
													//conflict = löse in einer angegebenen die angezeigten Konflikte automatisch
	                                                //           Konflikte werden in einer Datei mit <<<< oder >>>> angezeigt, etc.
													//rl       = Pfad zum lokalen repository
													//project  = Name des Projekts... gleich Verzeichnis unterhalb des lokalen Repositories
													//filepath = Gefolgt von dem Pfad zu der Datei, die den Konflikt hat. 
	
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
	public String getConnectionTypeDefault() throws ExceptionZZZ;
	public String readConnectionType() throws ExceptionZZZ;	
	
	public boolean isConnectionTypeSSH() throws ExceptionZZZ;
	public boolean isConnectionTypeHTTPS() throws ExceptionZZZ;
	public boolean isConnectionTypeGIT() throws ExceptionZZZ;
	
	public String readActionEnsureConnectionType() throws ExceptionZZZ;
	
}
