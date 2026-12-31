package use.jgit;

import java.io.File;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.InitCommand;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.SshSessionFactory;

import basic.zBasic.AbstractObjectWithFlagZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigAuthentificatedJGIT;
import use.jgit.config.IConfigLocalJGIT;
import use.jgit.start.protocol.ssh.JGitSshConfigZZZ;
import use.jgit.start.protocol.ssh.JgitStarterSSH;
import use.jgit.util.JgitUtilGIT;
import use.jgit.util.JgitUtilHTTPS;
import use.jgit.util.JgitUtilSSH;
import use.jgit.util.JgitUtilZZZ;

public abstract class AbstractJgitAuthentificated <T> extends AbstractJgitLocal<T> implements IJgitAuthentificated, IJgitAuthentificatedEnabledZZZ{
	//++++++++++++++++++++++++
	//EIGENTLICH NUR FÜR HTTPS, wie Kapseln oder für jedes Protokol eine eigene abstrakte Klasse???
	protected volatile CredentialsProvider credentialsProviderObject = null;	
	
	//Zugang per ACCESS TOKEN ( PAT ) in github: Account, ganz unten im Navigator "Developer Settings"
	protected String sPAT = ""; //Merke: GitHub verweigert das PUSHEN eines PAT-Werts durch sein Regelwerk, hier kann also keine statische Variable final definiert sein!!!
	//+++++++++++++++++++++++	
	
	protected volatile String sConnectionType=null;
	
	protected volatile String sRepositoryRemoteHost=null;
	protected volatile String sRepositoryRemoteAccount=null;
	protected volatile String sRepositoryBaseRemote=null; //Basis URL	
	
	public AbstractJgitAuthentificated() throws ExceptionZZZ{
		super();
	}
	
	public AbstractJgitAuthentificated(String[] saFlag) throws ExceptionZZZ{
		super(saFlag);
	}
	
	
	//############ GETTER  / SETTER
	
	//############# METHODEN
	
	//### aus IJGitAuthentificated
	@Override 
	public CredentialsProvider getCredentialsProviderObject() throws ExceptionZZZ{
		return this.credentialsProviderObject;
	}
	
	@Override
	public void setCredentialsProviderObject(CredentialsProvider objCredentialsProvider) throws ExceptionZZZ{
		this.credentialsProviderObject = objCredentialsProvider;
	}
	
	@Override
	public void setPersonalAccessToken(String sPat) throws ExceptionZZZ {
		this.sPAT = sPat;
	}

	@Override
	public String getPersonalAccessToken() throws ExceptionZZZ {		
		if(StringZZZ.isEmpty(this.sPAT)) {
			IConfigAuthentificatedJGIT objConfig = (IConfigAuthentificatedJGIT) this.getConfiguration();			
			return objConfig.readPersonalAccessToken();
		}else {
			return this.sPAT;
		}
	}
	
	@Override
	public String getRepositoryRemoteAccount() throws ExceptionZZZ {
		//Hier nur einfach zurückgeben. Andere Klassen werden das überschreiben, wenn sie z.B. eine search... machen.
		if(StringZZZ.isEmpty(this.sRepositoryRemoteAccount)) {
			IConfigAuthentificatedJGIT objConfig = (IConfigAuthentificatedJGIT) this.getConfiguration();			
			String sReturn = objConfig.readRepositoryRemoteAccount();
			this.sRepositoryRemoteAccount = sReturn;
		}			
		return this.sRepositoryRemoteAccount;
	}
	
	@Override
	public void setRepositoryRemoteAccount(String sRepositoryRemoteAccount) throws ExceptionZZZ {
		this.sRepositoryRemoteAccount = sRepositoryRemoteAccount;
	}
	
	@Override
	public String getConnectionType() throws ExceptionZZZ {
		if(StringZZZ.isEmpty(this.sConnectionType)) {
			IConfigAuthentificatedJGIT objConfig = (IConfigAuthentificatedJGIT) this.getConfiguration();			
			this.sConnectionType = objConfig.readConnectionType();			
		}
		return this.sConnectionType;		
	}

	@Override
	public void setConnectionType(String sConnectionType) throws ExceptionZZZ {
		this.sConnectionType = sConnectionType;
	}
	
	@Override
	public String getRepositoryRemoteHost() throws ExceptionZZZ {
		//Hier nur einfach zurückgeben. Andere Klassen werden das überschreiben, wenn sie z.B. eine search... machen.
		if(StringZZZ.isEmpty(this.sRepositoryRemoteHost)) {
			IConfigAuthentificatedJGIT objConfig = (IConfigAuthentificatedJGIT) this.getConfiguration();			
			String sReturn = objConfig.readRepositoryRemoteHost();			
			this.sRepositoryRemoteHost = sReturn;
		}
		return this.sRepositoryRemoteHost;		
	}

	@Override
	public void setRepositoryRemoteHost(String sRepositoryRemoteHost) throws ExceptionZZZ {
		this.sRepositoryRemoteHost = sRepositoryRemoteHost;
	}
	
	
	
	
	//###################################################################
	//#######################################
	@Override
	public boolean configureRepositoryLocal(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ {
		return super.configureRepositoryLocal(objConfig);
	}
	
	@Override
	public boolean configureRepositoryCommon(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			this.setConfiguration(objConfig);
			
			//ab Authentifizierung kommt hier was mit der ssh Sesion factory rein etc.
			
			//+++ Folgende Konfiguration könnten aus dem Alias und dem Repository geholt werden
			String sConnectionTypeIn = objConfig.readConnectionType();
			if(StringZZZ.isEmpty(sConnectionTypeIn) ) {
				//Diese Detail aus der .git\config Datei unter dem Alias auslesen.
				String sDirectoryRepositoryLocalRemote = this.getRepositoryTotalRemote();
				if(StringZZZ.isEmpty(sDirectoryRepositoryLocalRemote)) {
					ExceptionZZZ ez = new ExceptionZZZ("ConnectionType fehlt und remote Repository ist unerwartet nicht gesetzt.", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;
				}
				
				sConnectionTypeIn = JgitUtilZZZ.computeRepositoryConnectionTypeFromUrlRepo(sDirectoryRepositoryLocalRemote);
			}
			//Falls immer noch leer, Fehler!
			if(StringZZZ.isEmpty(sConnectionTypeIn) ) {
				ExceptionZZZ ez = new ExceptionZZZ("ConnectionType", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			
			//+++ Zugriff sicherstellen
			//### IDEE: Das in eigener Methode pro Klasse machen lassen, da z.B. der Credentialprovider nur bei HTTPS benötigt wird
			//         .configureGitAuthentification(...)
						
			//0) SshSessionFactory ... mit den verwendeten Ids, Pfaden, etc.
			//Das müsste eigentlich für HTTPS nicht gemacht werden.
			String sConnectionType = sConnectionTypeIn.toLowerCase();			
			if(sConnectionType.equalsIgnoreCase("https")) {
				System.out.println("Bei HTTPS wird keine SSH Session Factory benötigt");
				
				//+++ HTTPS Zugriff sicherstellen
				CredentialsProvider credentialsProvider = JgitUtilHTTPS.createCredentialsProviderByToken(this.getPersonalAccessToken());
				System.out.println("Git Credentials Provider created done.");
				this.setCredentialsProviderObject(credentialsProvider);
			}else {				
				JGitSshConfigZZZ.configure();
				System.out.println("Konfigurierte Ssh Session Factory: " + SshSessionFactory.getInstance().getClass());
			}			
			
			
			
			String sRepositoryRemoteAlias = objConfig.readRepositoryRemoteAlias();
			boolean bRemoteAliasAvailable = !StringZZZ.isEmpty(sRepositoryRemoteAlias);
//							if(StringZZZ.isEmpty(sRepositoryRemoteAlias)){
//								ExceptionZZZ ez = new ExceptionZZZ("Alias vom Remote Repository", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
//								throw ez;
//							}
			this.setRepositoryRemoteAlias(sRepositoryRemoteAlias);
			
			
			//Merke: Branch darf leer sein
			String sRepositoryBranch = objConfig.readRepositoryBranch();
			this.setRepositoryBranch(sRepositoryBranch);		


			bReturn = true;
		}//end main:
		return bReturn;
	}

	@Override
	public boolean configureGitCustom(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ {
		return super.configureGitCustom(objConfig);
	}
	
	@Override
	public boolean configureGit(IConfigAuthentificatedJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{				
			this.setConfiguration(objConfig);
			
			//### Soll das lokale Repository konfiguriert haben.			
			//    Die benoetigten Parameter aus dem Argumenten des Aufrufs holen. Wiederverwendbare Methode nutzen.					
			boolean bLocalRepositoryConfigured = this.configureRepositoryLocal(objConfig);
			if(bLocalRepositoryConfigured) {
				System.out.println("Lokales Repository erfolgreich konfiguriert");
			}else {
				System.out.println("Lokales Repository NICHT einzeln erfolgreich konfiguriert");
				//Wenn das so nicht geklappt hat, dann wurden die Details ggfs. einzeln übergeben... wir werden sehen.
			}
			
			boolean bCommonRepositoryConfigured = this.configureRepositoryCommon(objConfig);
			if(bCommonRepositoryConfigured) {
				System.out.println("Lokales Repository (common) erfolgreich konfiguriert");
			}else {
				System.out.println("Lokales Repository (common) NICHT einzeln erfolgreich konfiguriert");
				//Wenn das so nicht geklappt hat, dann wurden die Details ggfs. einzeln übergeben... wir werden sehen.
			}
			
			bReturn = this.configureGitCustom(objConfig);

			//wird separat gemacht... bReturn = this.createGit();
			
			
			//###################
			//+++ Prüfe, ob https oder ssh in der .git\config Datei steht
			//Stelle sicher, dass das gewünschte Protokoll passt. Also: Die URL in die Konfiguration eintragen.
			String sDirectoryRepositoryTotalLocal = this.getRepositoryLocalTotal();			
			if(StringZZZ.isEmpty(sDirectoryRepositoryTotalLocal)) {
				ExceptionZZZ ez = new ExceptionZZZ("Remote Alias nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
													
//			//#######################################################
//			//### Remote Konfigurationsdaten aus der Lokalen Konfiguration wiederverwenden
//			String sRepositoryRemoteAlias = this.getRepositoryRemoteAlias();
//			if(StringZZZ.isEmpty(sRepositoryRemoteAlias)) {
//				ExceptionZZZ ez = new ExceptionZZZ("Remote Alias nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			this.setRepositoryRemoteAlias(sRepositoryRemoteAlias);
//			
//			//#######################################################
//			//### Remote Konfigurationen erstmalig in der Remote Konfiguration auslesen
//			String sRepositoryRemoteHost = objConfig.readRepositoryRemoteHost();
//			if(StringZZZ.isEmpty(sRepositoryRemoteHost)) {
//				ExceptionZZZ ez = new ExceptionZZZ("Remote Host nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			this.setRepositoryRemoteHost(sRepositoryRemoteHost);
//			
//			String sRepositoryRemoteAccount = objConfig.readRepositoryRemoteAccount();
//			if(StringZZZ.isEmpty(sRepositoryRemoteAccount)) {
//				ExceptionZZZ ez = new ExceptionZZZ("Remote Account nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			this.setRepositoryRemoteAccount(sRepositoryRemoteAccount);
//			
//			//########################################################
//			//### Remote Konfigurationswerte ausrechnen, wichtig, da wir sie ja neu in die Konfiguration schreiben wollen.
//			//Problem: Wenn hier die GesamtRepositoryURL nur ausgelesen wird, dann passt das Protokol ggfs. nicht (https URL geht nicht beim ssh Weg.
////				//         Darum hier die remote Repository URL neu ausrechnen... 
//			//  Merke: Für HTTPS ist hier auch ein URL ohne SPAT erlaubt: url = https://github.com/firak01/1fgl_Test_repo_readwrite.git
//			//                                                            url = git@github.com:firak01/Projekt_Kernel02_JAZDummy.git
//			//Wenn es leer ist, wird dann auch (indirekt) neu berechnet
//			//String sRepositoryRemoteUrl = this.getRepositoryTotalRemote();
//			//Aber transparenter ist das direkte Berechnen
////			String sRepositoryRemoteUrl = this.computeRepositoryRemoteUrl();
////			if(StringZZZ.isEmpty(sRepositoryRemoteUrl)) {
////				ExceptionZZZ ez = new ExceptionZZZ("Remote URL nicht berechnet für lokales Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
////				throw ez;
////			}
//			
//			String sRepositoryRemoteBranch = this.getRepositoryBranch();
//			if(StringZZZ.isEmpty(sRepositoryRemoteBranch)) {
//				ExceptionZZZ ez = new ExceptionZZZ("Remote Branch nicht vorhanden für lokales Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			this.setRepositoryBranch(sRepositoryRemoteBranch);
			
			
			//######################################################
			//In das lokale Repository soll nun unbedingt der passende Eintrag in die GIT-Konfigurationsdatei 'config' gemacht werden
			//Erst einmal die "vorhandene url mit protokol"
			Repository repo = JgitUtilZZZ.getRepositoryObject(sDirectoryRepositoryTotalLocal, true);
			
			//Das .ensurchRemoteExists muss dann gemacht werden, wenn die neue URL ggfs. ausgerechnet wurde.
//			JgitUtilZZZ.ensureRemoteExists(repo, sRepositoryRemoteAlias, sRepositoryRemoteUrl, sRepositoryRemoteBranch, true);
			
			//##################################################
			//### Wieder auslesen zur Ausgabe.....							
			String sRepositoryRemoteUrlByAlias = repo.getConfig()
					       .getString("remote",sRepositoryRemoteAlias,"url");
			if(StringZZZ.isEmpty(sRepositoryRemoteUrlByAlias)){
				ExceptionZZZ ez = new ExceptionZZZ("Keine Remote Repository URL bei Verwendung des Alias '" + sRepositoryRemoteAlias, iERROR_PARAMETER_MISSING, AbstractJgitStarterRemote.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			String sRepositoryRemoteFetchByAlias = repo.getConfig()
				       .getString("remote",sRepositoryRemoteAlias,"fetch");
			if(StringZZZ.isEmpty(sRepositoryRemoteFetchByAlias)){
				ExceptionZZZ ez = new ExceptionZZZ("Kein Remote Repository FETCH bei Verwendung des Alias '" + sRepositoryRemoteAlias, iERROR_PARAMETER_MISSING, AbstractJgitStarterRemote.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
		
			System.out.println(ReflectCodeZZZ.getPositionCurrent() + ": Git-Repository verwendet bisher folgende Remote URL (gemaess Alias '"+ sRepositoryRemoteAlias + "'): '" + sRepositoryRemoteUrlByAlias +"'");
			System.out.println(ReflectCodeZZZ.getPositionCurrent() + ": Git-Repository verwendet bisher folgende Remote FETCH (gemaess Alias '"+ sRepositoryRemoteAlias + "'): '" + sRepositoryRemoteFetchByAlias +"'");
			
			this.setRepositoryTotalRemote(sRepositoryRemoteUrlByAlias);
			
//			//########################################################
//			//### Weitere Werte füllen
//			//+++ Folgende Konfiguration könnten aus dem Alias und dem Repository geholt werden
//			String sConnectionTypeIn = objConfig.readConnectionType();
//			if(StringZZZ.isEmpty(sConnectionTypeIn) ) {
//				//Diese Detail aus der .git\config Datei unter dem Alias auslesen.
//				String sDirectoryRepositoryLocalRemote = this.getRepositoryTotalRemote();
//				if(StringZZZ.isEmpty(sDirectoryRepositoryLocalRemote)) {
//					ExceptionZZZ ez = new ExceptionZZZ("ConnectionType fehlt und remote Repository ist unerwartet nicht gesetzt.", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
//					throw ez;
//				}
//				
//				sConnectionTypeIn = JgitUtilZZZ.computeRepositoryConnectionTypeFromUrlRepo(sDirectoryRepositoryLocalRemote);
//			}
//			//Falls immer noch leer, Fehler!
//			if(StringZZZ.isEmpty(sConnectionTypeIn) ) {
//				ExceptionZZZ ez = new ExceptionZZZ("ConnectionType", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			
//			String sRepositoryRemoteIn = this.computeRepositoryBaseRemote();
//			if(StringZZZ.isEmpty(sRepositoryRemoteIn)){
//				ExceptionZZZ ez = new ExceptionZZZ("URL zum entfernten/remote SSH Repository", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			this.setRepositoryBaseRemote(sRepositoryRemoteIn);

			//#######################################
			//### Eintragen von github.com in die C:\Users\<User>\.ssh\known_hosts Datei ist normalerweise notwendig.
			//### Es sollte aber mit der JschConfigSessionFactoryZZZ diese Prüfung verhindert werden.
			//### 
			//### Falls das nicht klappt oder doch eingetragen werden soll, können die notwendigen Einträge hier gefunden werden:
			//### https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/githubs-ssh-key-fingerprints?utm_source=chatgpt.com
			//###
			//######################################
		
			
			//+++ Zugriff sicherstellen
			//### IDEE: Das in eigener Methode pro Klasse machen lassen, da z.B. der Credentialprovider nur bei HTTPS benötigt wird
			//         .configureGitAuthentification(...)
			
			
//			//0) SshSessionFactory ... mit den verwendeten Ids, Pfaden, etc.
//			//Das müsste eigentlich für HTTPS nicht gemacht werden.
//			String sConnectionType = sConnectionTypeIn.toLowerCase();			
//			if(sConnectionType.equalsIgnoreCase("https")) {
//				System.out.println("Bei HTTPS wird keine SSH Session Factory benötigt");
//				
//				//+++ HTTPS Zugriff sicherstellen
//				CredentialsProvider credentialsProvider = JgitUtilHTTPS.createCredentialsProviderByToken(this.getPersonalAccessToken());
//				System.out.println("Git Credentials Provider created done.");
//				this.setCredentialsProviderObject(credentialsProvider);
//			}else {				
//				JGitSshConfigZZZ.configure();
//				System.out.println("Konfigurierte Ssh Session Factory: " + SshSessionFactory.getInstance().getClass());
//			}			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	//############# STATIC METHODEN

	//###############################################
	//### FLAG HANDLING
	//###############################################
	
	//### aus IJgitEnabledZZZ
	@Override
	public boolean getFlag(IJgitAuthentificatedEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}

	@Override
	public boolean setFlag(IJgitAuthentificatedEnabledZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlag(IJgitAuthentificatedEnabledZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitAuthentificatedEnabledZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagExists(IJgitAuthentificatedEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagSetBefore(IJgitAuthentificatedEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//###################################
	//### FLAGLOCAL Handling

	//### aus JgitEnabledZZZ	
	@Override
	public boolean getFlagLocal(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.getFlagLocal(objEnumFlag.name());
	}

	@Override
	public boolean setFlagLocal(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagLocal(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagLocal(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagLocal(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagLocalExists(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagLocalSetBefore(IJgitAuthentificatedEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}

	


	//###################################
	//### FLAG CUSTOM Handling
		
	@Override
	public boolean getFlagCustom(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.getFlagCustom(objEnumFlag.name());
	}

	@Override
	public boolean setFlagCustom(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagCustom(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagCustom(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagCustom(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagCustomExists(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagCustomSetBefore(IJgitAuthentificatedEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomSetBefore(objEnumFlag.name());
	}
}
