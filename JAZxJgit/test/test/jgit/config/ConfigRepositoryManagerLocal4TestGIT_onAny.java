package test.jgit.config;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import use.jgit.config.AbstractConfigRepositoryManagerLocalJGIT;
import use.jgit.manage.protocol.git.JgitRepositoryManagerLocalGIT;
import use.jgit.manage.protocol.https.JgitRepositoryManagerLocalHTTPS;

/** Hole die Informationen aus den Umgebungsvariablen beim Eclipse Start.
 *  Dies ist u.a. wichtig, weil sPAT (Personal Access Token) hier nicht hart coded stehen darf,
 *  dies wird beim Hochladen nach GitHub verboten und führt zu Probleme.
 * @author Fritz Lindhauer
 *
 */
public class ConfigRepositoryManagerLocal4TestGIT_onAny  extends AbstractConfigRepositoryManagerLocalJGIT{
	private static final long serialVersionUID = 662451230649662545L;

	public ConfigRepositoryManagerLocal4TestGIT_onAny() throws ExceptionZZZ {
		super();		
	}
	
	public ConfigRepositoryManagerLocal4TestGIT_onAny(String[] saArg) throws ExceptionZZZ {
		super(saArg); 
	} 
	
	//Merke: Für die JUnit Tests werden die Argumente nicht über die Kommandozeile übergeben, sondern sind hier "hart" verdrahtet.
	//  	 Darum sind die Pattern, Argument und ...Default... Methoden hier überflüssig.
	
	@Override
	public String getPatternStringDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] getArgumentArrayDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
	//######################################
	//### Spezielle Argumente, die nix mit dem Kernel zu tun haben
	//    LOKALE KONFIGURATION
	//++++++++++++++++++++++++++++++++++++++++++
	
	//### IConfigProjectZZZ
//	@Override
//	public String getProjectName() throws ExceptionZZZ {
//		return "Test_repo_JAZxJgit";
//	}
	
	@Override
	public String readProjectName() throws ExceptionZZZ {
		return "Test_repo_JAZxJgit";
	}
	
	//### aus IConfigStarterLocalJGIT
	//!!! Achtung: Damit arbeitet man mit dem remote "Hauptrepository", das über einen Umgebungsvariable definiert wurde, 
	//    Wenn man mit einem lokal extra erzeugten TEST Repository arbeiten will, ist das ein anderes.
	@Override
	public String readRepositoryLocalBaseDirectory() throws ExceptionZZZ {		
		return System.getenv("sRLZZZ");
	}		

	@Override
	public String readRepositoryProjectName() throws ExceptionZZZ {
		return "1fgl_Test_repo_JAZxJgit";
	}
	
	
	//++++++++++++++++++++++++++++++++++++++
	@Override
	public String readRepositoryBranch() throws ExceptionZZZ {
		return "master";
	}

	
	//++++++++++++++++++++++++++++++++++++++++++++++++	
	@Override
	public String readRepositoryRemoteAlias() throws ExceptionZZZ {
		return "origin";
	}
	
	
	//### aus IConfigWithAuthentificationJGIT
	@Override
	public String readConnectionType() throws ExceptionZZZ {
		return JgitRepositoryManagerLocalGIT.sPROTOCOL;
	}
	
	@Override
	public String readRepositoryRemoteHost() throws ExceptionZZZ {
		return System.getenv("sRRHZZZ");
	}
	
	@Override
	public String readRepositoryRemoteAccount() throws ExceptionZZZ {
		return System.getenv("sRRACZZZ");
	}
	
	//### aus IConfigRepositoryManagerJGIT
	@Override
	public boolean isRepositoryBare() throws ExceptionZZZ {
			return true;
	}

	@Override
	public String getRepositoryLocalBaseStringDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public File getRepositoryLocalBaseDirectoryDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getRepositoryProjectNameDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getRepositoryBranchDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getRepositoryBranchAll() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getRepositoryRemoteAliasDefault() throws ExceptionZZZ {
		// TODO Auto-generated method stub
		return null;
	}
}
