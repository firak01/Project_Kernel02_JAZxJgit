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
public abstract class AbstractJgitRepositoryManagerLocalZZZ<T> extends AbstractJgitAuthentificatedStarter<T> implements IJgitRepositoryManagerZZZ, IJgitAuthentificatedStarterEnabledZZZ{
	
	protected boolean bRepositoryBare = false;

	@Override
	public boolean isRepositoryBare() throws ExceptionZZZ{
		return this.bRepositoryBare;
	}
	
	@Override
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ {
		this.bRepositoryBare = bRepositoryBare;
	}
	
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
	
	
	//##########################################################
	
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

	
	//###################################################
	
}
