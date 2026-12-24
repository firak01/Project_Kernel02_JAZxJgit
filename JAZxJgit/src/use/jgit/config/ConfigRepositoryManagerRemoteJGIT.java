package use.jgit.config;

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
public class ConfigRepositoryManagerRemoteJGIT  extends AbstractConfigRepositoryManagerRemotelJGIT{
	private static final long serialVersionUID = 662451230649662545L;

	public ConfigRepositoryManagerRemoteJGIT() throws ExceptionZZZ {
		super();		
	}
	
	public ConfigRepositoryManagerRemoteJGIT(String[] saArg) throws ExceptionZZZ {
		super(saArg); 
	} 
}
