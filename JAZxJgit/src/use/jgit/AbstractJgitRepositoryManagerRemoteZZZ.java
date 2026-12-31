package use.jgit;

import java.io.File;
import java.util.EnumSet;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.api.errors.InvalidRemoteException;
import org.eclipse.jgit.api.errors.TransportException;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zKernel.flag.FlagZHelperZZZ;
import basic.zWin32.com.wmi.WMIZZZ;
import use.jgit.config.IConfigRepositoryManagerRemoteJGIT;
import use.jgit.util.JgitUtilZZZ;

public abstract class AbstractJgitRepositoryManagerRemoteZZZ <T> extends AbstractJgitAuthentificatedStarter<T> implements IJgitRepositoryManagerRemoteJGIT, IJgitRepostioryMangerRemoteEnabledZZZ{

	protected boolean bRepositoryBare = false;
	protected File objFileDirectory = null;
	
//	protected String sRepositoryRemoteUrl = null;
	
	//##############################
	public AbstractJgitRepositoryManagerRemoteZZZ() throws ExceptionZZZ{
		super();
	}
	
	public AbstractJgitRepositoryManagerRemoteZZZ(String[] saFlag) throws ExceptionZZZ{
		super(saFlag);
	}
	
	//### aus IJgitRepositoryManagerZZZ
	@Override
	public boolean isRepositoryBare() throws ExceptionZZZ{
		return this.bRepositoryBare;
	}
	
	@Override
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ {
		this.bRepositoryBare = bRepositoryBare;
	}
	
	
	public File getFileDirectory() throws ExceptionZZZ{
		File objReturn = null;
		main:{
			objReturn = this.objFileDirectory;
		}//end main:
		return objReturn;
	}
	public void setFileDirectory(File objFileDirectory) throws ExceptionZZZ{
		main:{
			if(objFileDirectory==null) {
				this.objFileDirectory=null;
				break main;
			}
			
			/* Alternativ ggfs. mit dem WorkspaceZZZ-Objekt arbeiten 
			String sRepositoryLocalBase = objConfig.readRepositoryLocalBaseDirectory();
			if(StringZZZ.isEmpty(sRepositoryLocalBase)){
				ExceptionZZZ ez = new ExceptionZZZ("Pfad zum lokalen Basis Repository", iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			this.setRepositoryLocalBase(sRepositoryLocalBase);
			
			
			String sRepositoryProjectName = objConfig.readRepositoryProjectName();
			if(StringZZZ.isEmpty(sRepositoryProjectName) & !bRemoteAliasAvailable){
				ExceptionZZZ ez = new ExceptionZZZ("Projektname der Repositories", iERROR_PARAMETER_MISSING, AbstractJgitLocal.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			this.setRepositoryProjectName(sRepositoryProjectName);
			
			String sDirectoryRepositoryTotalLocal = FileEasyZZZ.joinFilePathName(sRepositoryLocalBase, sRepositoryProjectName);
			File objDirectoryRepositoryLocalTotal = new File(sDirectoryRepositoryTotalLocal);
			if(!objDirectoryRepositoryLocalTotal.exists()){
				ExceptionZZZ ez = new ExceptionZZZ("Verzeichnis des Repositories existiert nicht '" + sDirectoryRepositoryTotalLocal + "'", iERROR_PARAMETER_VALUE, AbstractJgitLocal.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			this.setRepositoryTotalLocal(sDirectoryRepositoryTotalLocal);
			
			
			//Der Vollständigkeit halber: Eclipse Projektname
			String sProjectNameLocal = objConfig.readProjectName();
						
			if(StringZZZ.isEmpty(sProjectNameLocal)){
				ExceptionZZZ ez = new ExceptionZZZ("Projektname des Eclipse Projekts", iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			this.setProjectName(sProjectNameLocal);
			
			
			*/
			
			
			
			EnumSet<IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL> flags = EnumSet.of(
					IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.ENSURE_TARGETDIRECTORY,
					IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.USE_TARGETDIRECTORY_CREATE
					);

			//Ergebnis bei ENSURE_TARGETDIRECTORY und USE_TARGETDRIRECTORY_EMPTY = 20
			//         bei ENSURE_TARGETDIRECTORY und USE_TARGETDRIRECTORY_CREATE = 12
			//int mask = FlagZHelperZZZ.computeFlagZMask(flags); 
			//int mask = FlagZHelperZZZ.computeFlagZLocalSetBeforeMask(this, flags);
			//if ((mask & IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.USE_TARGETDIRECTORY_CREATE.getMask()) != 0) {
			boolean bMask = FlagZHelperZZZ.proofFlagZLocalAnySetBeforeMask(this, flags);
			if (bMask) {
					//Ansonsten noch eine Prüfung machen
					boolean bExists = FileEasyZZZ.exists(objFileDirectory);
					if(!bExists) {
						boolean bSuccess = FileEasyZZZ.createDirectory(objFileDirectory);
						if(!bSuccess) {
							ExceptionZZZ ez = new ExceptionZZZ("unable to create local directory: '" + objFileDirectory.getAbsolutePath() + "'", iERROR_RUNTIME, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getPositionCurrent());
							throw ez;
						}								
					}else {
						boolean bDirectory = FileEasyZZZ.isDirectory(objFileDirectory);
						if(!bDirectory){
							ExceptionZZZ ez = new ExceptionZZZ("existing file is not a local directory: '" + objFileDirectory.getAbsolutePath() + "'", iERROR_PARAMETER_VALUE, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getPositionCurrent());
							throw ez;
						}
														
						
						//muss das Verzeichnis noch leer sein ???
						//JA, Jgit setzt intern ein leeres Verzeichnis vorraus
						//org.eclipse.jgit.api.errors.JGitInternalException: Destination path "temp" already exists and is not an empty directory
						//at org.eclipse.jgit.api.CloneCommand.init(CloneCommand.java:162)
						
						
						boolean bDirectoryEmpty = FileEasyZZZ.isDirectoryEmpty(objFileDirectory);
						if(!bDirectoryEmpty){
							
							//Das Flag leeren?
							//Ein automatisches Leeren des Verzeichnisses halte ich für gefährlich
							
							//Aber auch das kann per Flag geregelt werden
							EnumSet<IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL> flags2 = EnumSet.of(
									IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.ENSURE_TARGETDIRECTORY,
									IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.USE_TARGETDIRECTORY_EMPTY
									);
							
							boolean bMask2 = FlagZHelperZZZ.proofFlagZLocalAnySetBeforeMask(this, flags2);
							if (bMask2) {
								//Merke: In meiner WinXP Umgebung muss zuvor der TGitCache - Prozess beendet werden.
								//Dauerhafter wäre: https://stackoverflow.com/questions/16773257/how-can-i-stop-and-start-tgitcache-exe-gracefully
								WMIZZZ objWmi = new WMIZZZ();
								boolean bRunning = objWmi.isProcessRunning("TGitCache.exe");
								if(bRunning) {
									objWmi.killProcessAll("TGitCache.exe");
								}								
								
								//Erst wenn der blockierende Task entfernt ist, kann das bedenkenlos gelöscht werden.
								boolean bSuccess = FileEasyZZZ.removeDirectoryContent(objFileDirectory);
								if(!bSuccess) {
									ExceptionZZZ ez = new ExceptionZZZ("unable to remove directory content: '" + objFileDirectory.getAbsolutePath() + "'", iERROR_PARAMETER_VALUE, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getPositionCurrent());
									throw ez;
								}
							}else { 
								ExceptionZZZ ez = new ExceptionZZZ("existing directory is not empty: '" + objFileDirectory.getAbsolutePath() + "'", iERROR_PARAMETER_VALUE, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getPositionCurrent());
								throw ez;
							}
						}
						
					}
			}
			this.objFileDirectory = objFileDirectory;
		}//end main:
	}
	
	
//	@Override
//	public void setRepositoryRemoteUrl(String sUrl) throws ExceptionZZZ {
//		this.sRepositoryRemoteUrl = sUrl;
//	}
//	
//	@Override
//	public String getRepositoryRemoteUrl() throws ExceptionZZZ {
//		return this.sRepositoryRemoteUrl;
//	}
	
	@Override
	public String computeRepositoryTotalRemote() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			String sConnectionType = this.getConnectionType();
			String sRepositoryRemoteUrl = this.getRepositoryTotalRemote();
			sReturn = JgitUtilZZZ.computeRepositoryUrlTotalFor(sConnectionType, sRepositoryRemoteUrl);
		}//end main:
		return sReturn;
	}
	
	
	//### aus .....
	@Override
	public boolean createGit() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			try {
				String sUrlRemote = this.getRepositoryTotalRemote();
				if(StringZZZ.isEmpty(sUrlRemote)) {
					ExceptionZZZ ez = new ExceptionZZZ("Remote URL, ggfs ausgerechnet oder aus der Kommandozeile.", iERROR_PROPERTY_MISSING, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;
				}
				
				File objFileDirectoryLocal = this.getFileDirectory();
				if(objFileDirectoryLocal==null) {
					ExceptionZZZ ez = new ExceptionZZZ("Lokales Zielverzeichnis, ggfs ausgerechnet oder aus der Kommandozeile.", iERROR_PROPERTY_MISSING, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;
				}
			
				Git git = Git.cloneRepository()
				        .setURI(sUrlRemote)
				        .setDirectory(objFileDirectoryLocal)
				        .call();
				
				this.setGitObject(git);
			} catch (InvalidRemoteException e) {
				e.printStackTrace();
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (TransportException e) {
				e.printStackTrace();
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (GitAPIException e) {
				e.printStackTrace();
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			}
			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	
	@Override
	public boolean createGit(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{			
			bReturn = this.configureGit(objConfig);							
			bReturn = this.createGit();			
		}//end main:
		return bReturn;		
	}
	
	@Override
	public boolean configureGit(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{		
			this.setConfiguration(objConfig);
			
			//### Soll das lokale Repository konfiguriert haben.			
			//    Die benoetigten Parameter aus dem Argumenten des Aufrufs holen. Wiederverwendbare Methode nutzen.					
			boolean bLocalRepositoryConfigured = this.configureRepositoryRemote(objConfig);
			if(bLocalRepositoryConfigured) {
				System.out.println("Remote Repository erfolgreich konfiguriert");
			}else {
				System.out.println("Remote Repository NICHT einzeln erfolgreich konfiguriert");
				//Wenn das so nicht geklappt hat, dann wurden die Details ggfs. einzeln übergeben... wir werden sehen.
			}
			
			boolean bCommonRepositoryConfigured = this.configureRepositoryCommon(objConfig);
			if(bCommonRepositoryConfigured) {
				System.out.println("Remote Repository (common) erfolgreich konfiguriert");
			}else {
				System.out.println("Remote Repository (common) NICHT einzeln erfolgreich konfiguriert");
				//Wenn das so nicht geklappt hat, dann wurden die Details ggfs. einzeln übergeben... wir werden sehen.
			}
			
			//### Remote Repository konfigurieren
			//Remote URL, ggfs ausgerechnet oder aus der Kommandozeile.
			//TODOGOON20261226;
			
			bReturn = this.configureGitCustom(objConfig);
			
		
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	

	
	@Override
	public boolean configureRepositoryLocal(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			if(objConfig==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Konfigurationsobjekt mit den entgegengenommenen Argumente, ggfs aus der Kommandozeile.", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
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
				ExceptionZZZ ez = new ExceptionZZZ("ConnectionType", iERROR_PARAMETER_MISSING, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	@Override
	public boolean configureRepositoryRemote(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			if(objConfig==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Konfigurationsobjekt mit den entgegengenommenen Argumente, ggfs aus der Kommandozeile.", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			String sUrlRemoteIn = objConfig.readRepositoryRemoteUrl();
			if(StringZZZ.isEmpty(sUrlRemoteIn)) {
				ExceptionZZZ ez = new ExceptionZZZ("Remote UrlConnectionType fehlt und remote Repository ist unerwartet nicht gesetzt.", iERROR_PARAMETER_MISSING, JgitStarterMain.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			String sUrlRemote = sUrlRemoteIn;
		
			
			String sConnectionTypeIn = objConfig.readConnectionType();
			String sConnectionType = sConnectionTypeIn;
			String sConnectionTypeFromUrlRemote = null;
			if(StringZZZ.isEmpty(sConnectionTypeIn) ) {
				//Anders als beim LakalenRepository Manager, kann dieser Wert nicht aus der lokalen Konfiguration ausgelesen werden.		
				//sConnectionTypeFromUrlRemote = JgitUtilZZZ.computeRepositoryConnectionTypeFromUrlRepo(sUrlRemote);
				sConnectionTypeFromUrlRemote = JgitUtilZZZ.computeRepositoryProtocolFromUrlRepo(sUrlRemote);
				sConnectionType = sConnectionTypeFromUrlRemote;
			}
			
			//Falls immer noch leer, Fehler!
			if(StringZZZ.isEmpty(sConnectionType) ) {
				ExceptionZZZ ez = new ExceptionZZZ("ConnectionType", iERROR_PARAMETER_MISSING, AbstractJgitRepositoryManagerRemoteZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			//Vergleich: muss eine neue Url errechnet werden, falls die Url und der übergebne abweichen
			if(sConnectionTypeFromUrlRemote==null) {
				//sConnectionTypeFromUrlRemote = JgitUtilZZZ.computeRepositoryConnectionTypeFromUrlRepo(sUrlRemote);
				sConnectionTypeFromUrlRemote = JgitUtilZZZ.computeRepositoryProtocolFromUrlRepo(sUrlRemote);
			}
			if(!sConnectionType.equalsIgnoreCase(sConnectionTypeFromUrlRemote)) {
				//Die Url neu für den "Wunsch" ConnectionType ausrechen
				sUrlRemote = JgitUtilZZZ.computeRepositoryUrlTotalFor(sConnectionType, sUrlRemote);
			}
			this.setRepositoryTotalRemote(sUrlRemote);

			//########################################################
			//### Das lokale Zielverzeichnis
			//wurde schon vorher als Eingagsvariable geholt
			//String sDirectory = objConfig.readActionCloneToValue();
			//File objFileDirectory = new File(sDirectory);
			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	

	@Override
	public boolean configureGitCustom(IConfigRepositoryManagerRemoteJGIT objConfig) throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return false;
	}
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	@Override
	public abstract boolean cloneRepositoryTo(File obFileDirectory) throws ExceptionZZZ;
		
	@Override
	public abstract boolean cloneRepositoryTo(IConfigRepositoryManagerRemoteJGIT objConfig, File obFileDirectory) throws ExceptionZZZ;
	
	
	//############# STATIC METHODEN

	//###############################################
	//### FLAG HANDLING
	//###############################################
	
	//### aus IJgitAuthentificatedStarterEnabledZZZ
	@Override
	public boolean getFlag(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}

	@Override
	public boolean setFlag(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlag(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagExists(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagSetBefore(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	
	//### aus Jgit...LocalEnabledZZZ	
	@Override
	public boolean getFlagLocal(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.getFlagLocal(objEnumFlag.name());
	}

	@Override
	public boolean setFlagLocal(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagLocal(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagLocal(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagLocal(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagLocalExists(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagLocalSetBefore(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	public static int computeFlagMask(EnumSet<IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL> flags) {
	    int result = 0;

	    for (IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL f : flags) {
	        result |= f.getMask(); // Bit setzen
	    }

	return result;
	}

	


	//###################################
	//### FLAG CUSTOM Handling
		
	@Override
	public boolean getFlagCustom(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.getFlagCustom(objEnumFlag.name());
	}

	@Override
	public boolean setFlagCustom(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagCustom(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagCustom(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagCustom(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagCustomExists(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagCustomSetBefore(IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomSetBefore(objEnumFlag.name());
	}
}
