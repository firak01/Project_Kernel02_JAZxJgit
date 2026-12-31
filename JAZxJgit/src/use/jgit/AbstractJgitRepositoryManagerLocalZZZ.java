package use.jgit;

import java.io.File;

import org.eclipse.jgit.api.CloneCommand;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.InitCommand;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.api.errors.InvalidRemoteException;
import org.eclipse.jgit.api.errors.TransportException;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.SshSessionFactory;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import use.jgit.config.IConfigRepositoryManagerLocalJGIT;
import use.jgit.config.IConfigStarterLocalJGIT;
import use.jgit.start.protocol.ssh.JGitSshConfigZZZ;
import use.jgit.start.protocol.ssh.JgitStarterSSH;
import use.jgit.util.JgitUtilHTTPS;
import use.jgit.util.JgitUtilZZZ;

/** Diese Repository Manager setzen ein lokal konfiguriertes Repository voraus.
 *  Gecloned wird dann zwar aus dem Remote Repository in ein anderes lokales Verzeichnis.
 *  
 *  Allgemein für das Klonene eines Repositories:
 *  Dieses neue Repository kann ggfs. als "bare" konfigiriert werden.
 *  
 *  - a bare repository is more space efficient since it has no working tree (it's as space efficient as any repository that has no working tree, though).
 
 
Detailierter: 
Ein Bare Repository ist ein Git-Repository, das ausschließlich die internen Git-Verwaltungsdaten enthält, aber kein ausgechecktes Arbeitsverzeichnis (Working Tree) besitzt.

Es enthält also beispielsweise:
- Git-Objekte (Commits, Blobs, Trees)
- Branch-Referenzen
- Tags
- Konfiguration
- Index- und Repository-Verwaltungsinformationen
Allerdings gibt es keine ausgecheckten Quelldateien, an denen man direkt arbeiten könnte.
 *  
 *  
 * @author Fritz Lindhauer
 *
 * @param <T>
 */
public abstract class AbstractJgitRepositoryManagerLocalZZZ<T> extends AbstractJgitAuthentificatedStarter<T> implements IJgitRepositoryManagerLocalJGIT, IJgitRepostioryMangerLocalEnabledZZZ{
	
	protected boolean bRepositoryBare = false;
	
	//##############################
	public AbstractJgitRepositoryManagerLocalZZZ() throws ExceptionZZZ{
		super();
	}
	
	public AbstractJgitRepositoryManagerLocalZZZ(String[] saFlag) throws ExceptionZZZ{
		super(saFlag);
	}
	
	
	//### aus IJgitLocal
	//Überschriebene Methode, hier kann die Url ggfs. komplett übergeben worden sein
	@Override 
	public String getRepositoryTotalRemote() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			sReturn = super.getRepositoryTotalRemote();
			if(!StringZZZ.isEmpty(sReturn)) break main;
			
			//Falls nicht explizit übergeben wurde, neu ausrechnen
			//Aber bisher nicht notwendig
			//sReturn = this.computeRepositoryTotalLocal();
		}//end main:
		return sReturn;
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
	
	
	//### aus .....
	@Override
	public boolean createGitCustom(InitCommand objInitCommand) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			if(this.isRepositoryBare()) {
				objInitCommand.setBare(true);
			}
		}//end main:
		return bReturn;
	}
	
	@Override
	public boolean configureGitCustom(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			
			boolean bRepositoryBare = objConfig.isRepositoryBare();
			this.isRepositoryBare(bRepositoryBare);
									
		}//end main:
		return bReturn;
	}

	//#######################################
	@Override
	public boolean configureGit(IConfigRepositoryManagerLocalJGIT objConfig) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{				
			bReturn = super.configureGit(objConfig);
		}//end main:
		return bReturn;
	}
	
	
	//Methoden
	@Override
	public boolean cloneRepositoryTo(File objFileBaseDirectory) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			try {
				IConfigRepositoryManagerLocalJGIT objConfig = (IConfigRepositoryManagerLocalJGIT) this.getConfiguration();
				
				boolean bSuccess = this.configureGit(objConfig);
				if(!bSuccess) break main;
				
				//Man braucht das Git - Objekt hier nicht. Git git = this.getGitObject();

				String sUriRemote = this.getRepositoryTotalRemote();
				if(StringZZZ.isEmpty(sUriRemote)) {
					ExceptionZZZ ez = new ExceptionZZZ("RepositoryTotalRemote", iERROR_PROPERTY_MISSING, AbstractJgitRepositoryManagerLocalZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;				
				}
				
				String sRepositoryProject = objConfig.readRepositoryProjectName();
				String sFileDirctoryRepositoryProject = FileEasyZZZ.joinFilePathName(objFileBaseDirectory, sRepositoryProject);
				File objFileDirectoryRepositoryProject = new File(sFileDirctoryRepositoryProject);
				
				
				CredentialsProvider credentialsProvider = this.getCredentialsProviderObject();
				
				CloneCommand cloneCommand = Git.cloneRepository();
				
				if(credentialsProvider!=null) { cloneCommand.setCredentialsProvider(credentialsProvider); }
				cloneCommand.setURI(sUriRemote)
				.setDirectory(objFileDirectoryRepositoryProject)
				.call();
			} catch (InvalidRemoteException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (TransportException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (GitAPIException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			}
			bReturn = true;
		}//end main:
		return bReturn;		
	}
	
	@Override
	public boolean cloneRepositoryTo(IConfigRepositoryManagerLocalJGIT objConfig, File objFileDirectory) throws ExceptionZZZ {
		boolean bReturn = false;
		main:{
			try {
				boolean bSuccess = this.configureGit(objConfig);
				if(!bSuccess) break main;
				
				//Man braucht das Git - Objekt hier nicht. Git git = this.getGitObject();

				String sUriRemote = this.getRepositoryTotalRemote();
				if(StringZZZ.isEmpty(sUriRemote)) {
					ExceptionZZZ ez = new ExceptionZZZ("RepositoryTotalRemote", iERROR_PROPERTY_MISSING, AbstractJgitRepositoryManagerLocalZZZ.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;				
				}
				
				CredentialsProvider credentialsProvider = this.getCredentialsProviderObject();
				
				CloneCommand cloneCommand = Git.cloneRepository();
				
				if(credentialsProvider!=null) { cloneCommand.setCredentialsProvider(credentialsProvider); }
				cloneCommand.setURI(sUriRemote)
				.setDirectory(objFileDirectory)
				.call();
			} catch (InvalidRemoteException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (TransportException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			} catch (GitAPIException e) {
				ExceptionZZZ ez = new ExceptionZZZ(e);
				throw ez;
			}
		}//end main:
		return bReturn;		
	}

	
	//############# STATIC METHODEN

	//###############################################
	//### FLAG HANDLING
	//###############################################
	
	//### aus IJgitRepostioryMangerLocalEnabledZZZ
	@Override
	public boolean getFlag(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}

	@Override
	public boolean setFlag(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlag(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagExists(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagSetBefore(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}
	

	//### aus Jgit...LocalEnabledZZZ	
	@Override
	public boolean getFlagLocal(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.getFlagLocal(objEnumFlag.name());
	}

	@Override
	public boolean setFlagLocal(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagLocal(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagLocal(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagLocal(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagLocalExists(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagLocalSetBefore(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}

	


	//###################################
	//### FLAG CUSTOM Handling
		
	@Override
	public boolean getFlagCustom(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.getFlagCustom(objEnumFlag.name());
	}

	@Override
	public boolean setFlagCustom(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagCustom(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagCustom(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagCustom(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagCustomExists(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagCustomSetBefore(IJgitRepostioryMangerLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomSetBefore(objEnumFlag.name());
	}
	
}
