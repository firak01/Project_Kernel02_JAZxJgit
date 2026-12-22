package test.jgit.config;

import basic.zBasic.ExceptionZZZ;
import use.jgit.manage.protocol.https.JgitRepositoryManagerLocalHTTPS;

/** Hole die Informationen aus den Umgebungsvariablen beim Eclipse Start.
 *  Dies ist u.a. wichtig, weil sPAT (Personal Access Token) hier nicht hart coded stehen darf,
 *  dies wird beim Hochladen nach GitHub verboten und führt zu Probleme.
 * @author Fritz Lindhauer
 *
 */
public class ConfigRepositoryManagerLocal4TestHTTPS_onAny  extends ConfigRepositoryManagerLocal4TestGIT_onAny{
	private static final long serialVersionUID = 662451230649662545L;

	public ConfigRepositoryManagerLocal4TestHTTPS_onAny() throws ExceptionZZZ {
		super();		
	}
	
	public ConfigRepositoryManagerLocal4TestHTTPS_onAny(String[] saArg) throws ExceptionZZZ {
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

	
	//### aus IConfigStarterLocalJGIT	

	
	//### aus IConfigWithAuthentificationJGIT
	@Override
	public String readConnectionType() throws ExceptionZZZ {
		return JgitRepositoryManagerLocalHTTPS.sPROTOCOL;
	}
	
	@Override
	public String readPersonalAccessToken() throws ExceptionZZZ{
		return System.getenv("sPATZZZ");
	}
	
	//### aus IConfigRepositoryManagerJGIT
	
}
