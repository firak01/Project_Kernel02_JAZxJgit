package use.jgit.upkeep;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.Repository;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zBasic.util.file.txt.stream.FileTextReaderZZZ;
import basic.zBasic.util.file.txt.stream.FileTextWriterZZZ;
import basic.zBasic.util.system.Syso;
import basic.zBasic.util.system.SystemSingletonZZZ;
import use.jgit.AbstractJgitLocal;
import use.jgit.AbstractJgitStarterLocal;
import use.jgit.JgitResolverMain;
import use.jgit.JgitStarterMain;
import use.jgit.config.IConfigWithAuthentificationJGIT;
import use.jgit.start.protocol.ssh.JgitStarterSSH;
import use.jgit.config.IConfigJGIT;
import use.jgit.config.IConfigLocalJGIT;
import use.jgit.config.IConfigResolverJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;
import use.jgit.config.IConfigUpkeeperJGIT;
import use.jgit.tool.resolve.JgitResolverConflictPostUtilZZZ;
import use.jgit.tool.resolve.JgitResolverDeletedUtilZZZ;
import use.jgit.util.JgitUtilZZZ;

//Hier muss nur auf das Repository zugegriffen werden. 
//Also kein Commit, kein Status.
public class JgitUpkeeperLocalGIT<T> extends AbstractJgitLocal<T> implements IJgitUpkeeper, IJgitUpkeeperEnabled{
	private static final long serialVersionUID = 521157607363069534L;	
//	private List<File> listFile=null; //Liste von Dateien, hier die Dateien mit Konfliktmarker
//	private List<String> listasFileSuccess=null; //Liste von Strings, als absoluter Dateipfad
//	private List<String> listasFileFailed=null; //Liste von Strings, als absoluter Dateipfad	
//	
//	private List<String> listasRepositoryPaths=null; //Liste von Strings, die Dateipfaden im Repository entsprechen.
//	private List<String> listasRepositoryPathsSuccess=null; //Liste von Strings, die Dateipfaden im Repository entsprechen.
//	private List<String> listasRepositoryPathsFailed=null; //Liste von Strings, die Dateipfaden im Repository entsprechen.	
	
	//### Konstruktor
	public JgitUpkeeperLocalGIT() throws ExceptionZZZ {	
		super();			
	}
	
	public JgitUpkeeperLocalGIT(IConfigStarterLocalJGIT objConfig) throws ExceptionZZZ {	
		super();	
		this.setConfiguration(objConfig);
	}
	
	
	//#########################################################################
	//### aus IJgitUpkeeper
	@Override
	public boolean ensureConnectionTypeit(IConfigUpkeeperJGIT objConfig, String sConnectionTypeIn) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			if(objConfig==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Konfigurationsobjekt mit den entgegengenommenen Argumente der Kommandozeile.", iERROR_PARAMETER_MISSING, JgitUpkeeperLocalGIT.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(StringZZZ.isEmptyTrimmed(sConnectionTypeIn)) {
				ExceptionZZZ ez = new ExceptionZZZ("ConnectionType, ggfs. als Argument der Kommandozeile.", iERROR_PARAMETER_MISSING, JgitUpkeeperLocalGIT.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			String sConnectionType = sConnectionTypeIn.toUpperCase();
			
			//################################################
			//### Die benoetigten Parameter aus dem Argumenten des Aufrufs holen												
			
			//Hole irgendwie das lokale Git								
			boolean bSuccess = this.createGit((IConfigLocalJGIT) objConfig);
			if(bSuccess) {
				System.out.println("Git erfolgreich konfiguriert und erstellt.");
			}else {
				System.out.println("Git NICHT erfolgreich konfiguriert und erstellt.");
				break main;
			}
							
			Git git = this.getGitObject();
			
			//Ggfs. ist der Projektname, als Dateiverzeichnisname für die Suche wichtig.
			//String sProjectName = objConfig.readRepositoryProjectName();
						
			boolean bPrintOutput = SystemSingletonZZZ.getInstance().getPrintLevelOverall()>=objConfig.getPrintLevelOverall();//IConfigZZZ.iPRINT_LEVEL_ALL;
			bReturn = this.ensureConnectionType(git, sConnectionType);			
			if(bReturn) {
				System.out.println("ensureConnectionType für '" + sConnectionType + "' erfolgreich");
			}else {
				System.out.println("ensureConnectionType für '" + sConnectionType + "' NICHT erfolgreich");
				break main;
			}			
			
	   
			git.close();			
			bReturn = true;
				
		}//end main:
		return bReturn;
	}
	
	@Override
	public boolean ensureConnectionType(Git git, String sConnectionTypeIn) throws ExceptionZZZ {		
		boolean bReturn = false;
		main:{
			if (git == null) {
	            throw new IllegalArgumentException("git must not be null");
	        }
			
					
			if(StringZZZ.isEmptyTrimmed(sConnectionTypeIn)) {
				ExceptionZZZ ez = new ExceptionZZZ("Name des ConnectionType, Argument aus der Kommandozeile.", iERROR_PARAMETER_MISSING, JgitUpkeeperLocalGIT.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			String sConnectionType = sConnectionTypeIn.toUpperCase();
				
			
			
			
			//+++++++++
			//+++ Prüfe, ob https oder ssh in der .git\config Datei steht
			//Stelle sicher, dass das gewünschte Protokoll passt. Also: Die URL in die Konfiguration eintragen.
			String sDirectoryRepositoryTotalLocal = this.getRepositoryLocalTotal();			
			if(StringZZZ.isEmpty(sDirectoryRepositoryTotalLocal)) {
				ExceptionZZZ ez = new ExceptionZZZ("Remote Alias nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			String sRepositoryRemoteAlias = this.getRepositoryRemoteAlias();
			if(StringZZZ.isEmpty(sRepositoryRemoteAlias)) {
				ExceptionZZZ ez = new ExceptionZZZ("Remote Alias nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
	
	
			String sRepositoryRemoteBranch = this.getRepositoryBranch();
					if(StringZZZ.isEmpty(sRepositoryRemoteBranch)) {
						ExceptionZZZ ez = new ExceptionZZZ("Remote Branch nicht vorhanden für Verzeichnis '" + sDirectoryRepositoryTotalLocal + "'" , iERROR_PARAMETER_MISSING, JgitStarterSSH.class, ReflectCodeZZZ.getMethodCurrentName());
						throw ez;
					}
	
	
			//In das lokale Repository soll nun unbedingt der passende Eintrag in die GIT-Konfigurationsdatei 'config' gemacht werden
			Repository repo = JgitUtilZZZ.getRepositoryObject(sDirectoryRepositoryTotalLocal, true);
			
			//Das Ziel ist es die aktuelle RepoUrl für den Branch und den RepositoryRemoteAlias auszulesen.
			String sRepositoryRemoteUrl = JgitUtilZZZ.readRemoteUrl(repo, sRepositoryRemoteAlias, sRepositoryRemoteBranch);
			System.out.println(ReflectCodeZZZ.getPositionCurrent() + "RemotUrl alt: " + sRepositoryRemoteUrl);
			
			//Dann die neue URL generieren, die alte wird dabei zuerst zerlegt und dann neu zusammengebaut
			String sRepositoryRemoteUrlNew = JgitUtilZZZ.changeRepositoryUrlTotalToProtocol(sConnectionType, sRepositoryRemoteUrl);
			System.out.println(ReflectCodeZZZ.getPositionCurrent() + "RemotUrl neu: " + sRepositoryRemoteUrlNew);
			
			boolean bOverwrite = true;
			JgitUtilZZZ.ensureRemoteExists(repo, sRepositoryRemoteAlias, sRepositoryRemoteUrlNew, sRepositoryRemoteBranch, bOverwrite);
			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	
	
	//###############################################
	//### FLAG HANDLING
	//###############################################
			
	//### aus IJgitUpkeepEnabled	
	@Override
	public boolean getFlag(IJgitUpkeeperEnabled.FLAGZ objEnum_IJgitUpkeeperEnabled) throws ExceptionZZZ {
		return this.getFlag(objEnum_IJgitUpkeeperEnabled.name());
	}
	
	@Override
	public boolean setFlag(IJgitUpkeeperEnabled.FLAGZ objEnum_IJgitUpkeeperEnabled, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnum_IJgitUpkeeperEnabled.name(), bFlagValue);
	}
	
	@Override
	public boolean[] setFlag(IJgitUpkeeperEnabled.FLAGZ[] objaEnum_IJgitUpkeeperEnabled, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnum_IJgitUpkeeperEnabled)) {
				baReturn = new boolean[objaEnum_IJgitUpkeeperEnabled.length];
				int iCounter=-1;
				for(IJgitUpkeeperEnabled.FLAGZ objEnum_IJgitResolverEnabled:objaEnum_IJgitUpkeeperEnabled) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnum_IJgitResolverEnabled, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IJgitUpkeeperEnabled.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IJgitUpkeeperEnabled.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//###################################
	//### FLAGLOCAL Handling
		
	@Override
	public boolean getFlagLocal(IJgitUpkeeperEnabled.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.getFlagLocal(objEnumFlag.name());		
	}

	@Override
	public boolean setFlagLocal(IJgitUpkeeperEnabled.FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagLocal(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagLocal(IJgitUpkeeperEnabled.FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitUpkeeperEnabled.FLAGZLOCAL objEnum_IJgitUpkeeperEnabled:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagLocal(objEnum_IJgitUpkeeperEnabled, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagLocalExists(IJgitUpkeeperEnabled.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagLocalSetBefore(IJgitUpkeeperEnabled.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalSetBefore(objEnumFlag.name());
	}

	//###################################
	//### FLAGCUSTOM Handling
		
	@Override
	public boolean getFlagCustom(IJgitUpkeeperEnabled.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.getFlagCustom(objEnumFlag.name());		
	}

	@Override
	public boolean setFlagCustom(IJgitUpkeeperEnabled.FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagCustom(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagCustom(IJgitUpkeeperEnabled.FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitUpkeeperEnabled.FLAGZCUSTOM objEnum_IJgitUpkeeperEnabled:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagCustom(objEnum_IJgitUpkeeperEnabled, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagCustomExists(IJgitUpkeeperEnabled.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagCustomSetBefore(IJgitUpkeeperEnabled.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomSetBefore(objEnumFlag.name());
	}
}

