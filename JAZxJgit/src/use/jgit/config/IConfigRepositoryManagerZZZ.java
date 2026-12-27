package use.jgit.config;

import basic.zBasic.ExceptionZZZ;
import basic.zKernel.IKernelConfigZZZ;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.start.protocol.ssh.JgitStarterSSH;

public interface IConfigRepositoryManagerZZZ { //Das soll sowohl remote als auch lokal funktionieren... als nicht extends IConfigWithAuthentificationJGIT{
	//#####################################################################
	//####### Konfiguration der Argumgentuebergabe von aussen an das Program (s. GetOptZZZ).
	//Merke1: Ein Doppelpunkt bedeutet "es folgt ein Wert". 
	//        Moeglich ist auch ein Pipe "|" nachfolgend. D.h. es gibt dazu keinen Wert.
	//        Entsprechend wird ein Wert ohne "|" gesehen.
	//Merke2: Es ist auch moeglich Argumente mit mehr als 2 Zeichen zu definieren.	
	final static String sPATTERN4GIT_REMOTE_DEFAULT=IKernelConfigZZZ.sPATTERN4CONFIG_DEFAULT + "rr:project:cloneto:" + JgitStarterSSH.sPROTOCOL +"|" + JgitStarterHTTPS.sPROTOCOL + "|" + JgitStarterGIT.sPROTOCOL +"|" + "pat:rrh:rra:rrac:branch:";	
													  //Aktionen und Argumente, hier verwendet und definiert:
	                                                  //cloneto = Erstelle ein komplett neues Repository. Argument: Lokaler Ordner 
													  //ConnectionType: s. Starter, HTTPS oder SSH oder GIT, damit kann man die angegebene URL übersteuern
	
													  //project = s.Starter. , Name des Repository, Ohne Basis
	                                                  //rr      = Repository remote, die Url von dem Repository, das gecloned werden soll
													  //          Ist die Url angegeben, dann kann man sie nehmen. 
	                                                  //          Weicht das Protokoll vom ConnectionType ab, wird eine zum ConnectionType passende Url ausgerechnet. 
	
	                                                  //Aktionen und Argumente in den "Startern" definiert:
													  //Aktionen, ggfs. kombinierbar, aber meist nur 1 pro start:
	                                                  //                pull, commit, fetch, push, commitPush 
													  //ConnectionType: HTTPS oder SSH oder GIT, damit kann man die angegebene URL übersteuern
	
													  //gefolgt jeweils von einer URL
													  //pat = Personal Access Token fuer HTTPS
													  //rl  = Repository local, Basis Pfad
													  //rrh  = Repository remote, Host
													  //rra  = Repository remote, Alias. Wie in .git\config Datei angegeben
													  //rrac = Repository remote, Account
													  //project = Name des Repository, ohne Basis
													  //comment = Kommentar, z.B. für einen Commit
	
													  //Merke: sPATTERN4FLAG_DEFAULT besteht aus
	                                              	  //z = Flags, die dann JSON aehnlich uebergeben werden
													  //zlocal = Lokale Flags, die dann JSON aehnlich uebergeben werden
	final static String sPATTERN_DEFAULT= sPATTERN4GIT_REMOTE_DEFAULT + IKernelConfigZZZ.sPATTERN4FLAG_DEFAULT;
	final static String sFLAGZ_DEFAULT="{}";      //leerer JSON aehnlicher String für zu setztende Flags, z.B. gefuellt {"DEBUGUI_PANELLABEL_ON":true}
	

	//#################################
	//ist das Repository "bare", das wird für die JUnit-Tests gebraucht
	//und nicht aus einem Kommandozeilen-Argument ausgelesen
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ;
	public boolean isRepositoryBare() throws ExceptionZZZ;
		
		
	//#################################
	//Auslesen von Argmenten aus der Kommandozeile
	public String readActionCloneTo() throws ExceptionZZZ;
	public String readActionCloneToValue() throws ExceptionZZZ;
	
	public String readRepositoryRemoteUrl() throws ExceptionZZZ;
}
