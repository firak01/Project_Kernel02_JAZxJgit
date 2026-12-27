package use.jgit.config;

import java.util.ArrayList;
import java.util.List;

import basic.zBasic.ExceptionZZZ;
import basic.zKernel.GetOptZZZ;
import basic.zKernel.config.help.IKernelConfigHeaderLineZZZ;
import basic.zKernel.config.help.IKernelConfigHelpLineZZZ;
import basic.zKernel.config.help.KernelConfigHeaderLineZZZ;
import basic.zKernel.config.help.KernelConfigHelpLineZZZ;


/**Klasse enthaelt die Werte, die im Kernel als default angesehen werden.
	 *- ApplicationKey: FGL
	 * - SystemNumber: 01
	 * - Verzeichnis: c:\\fglKernel\\KernelConfig
	 * - Datei:		ZKernelConfigKernel_default.ini
	
	Verwende eine eigene Klasse, die KernelConfigZZZ erweitert, um für eine Spezielles Projekt andere Werte zu verwenden.
	
	Siehe IConfigDEV:
	final static String sPATTERN_DEFAULT="pull|push|ssh|https|rl:pat:rrh:rra:rrac:z:"; //ConnectionType: HTTPS oder SSH
	
	Beispiele für Kommandozeilenstrings:
	aa) -pull -https -pat -rra origin -rl C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy
	Problem mit dem Doppelpunkt in https: und im Dateipfad C: 
	ab) -pull -https -pat -rrh "github.com" -rrac=firak01 -project="Projekt_Kernel02_JAZDummy" -rl C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy
	
	ba) -pull -ssl -rra origin -rl C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy
	bb) -pull -ssl -rrh "github.com" -racc=firak01 -project=Projekt_Kernel02_JAZDummy -rl C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy
	
 * @author lindhauer
 *
 */
public abstract class AbstractConfigRepositoryManagerRemotelJGIT extends AbstractConfigAuthentificatedRemoteJGIT  implements IConfigRepositoryManagerRemoteJGIT{ //AbstractConfigStarterLocalJGIT implements IConfigRepositoryManagerLocalJGIT{ 
	private static final long serialVersionUID = 1229381223690096548L;
	
	protected boolean bRepositoryBare = false;
	
	public AbstractConfigRepositoryManagerRemotelJGIT() throws ExceptionZZZ{
		super();
	}
	public AbstractConfigRepositoryManagerRemotelJGIT(String[] saArg) throws ExceptionZZZ {
		super(saArg); 
	} 
	
	
	//### aus IConfigRepositoryManagerZZZZ
	@Override
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ {
		this.bRepositoryBare = bRepositoryBare;
	}
	@Override
	public boolean isRepositoryBare() throws ExceptionZZZ {
		return this.bRepositoryBare;
	}
	
	//Merke: Action wird anhand des "Vorhandensein des Wertes dafür" bestimmt
	@Override
	public String readActionCloneTo() throws ExceptionZZZ {
		return readAction("cloneto");
	}
	
	@Override
	public String readActionCloneToValue() throws ExceptionZZZ {
		return readActionValue("cloneto");
	}
	
	//Normale Argumente werden als Wert ausgelesen
	@Override
	public String readRepositoryRemoteUrl() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("rr");			
		}//end main:		
		return sReturn;
	}
			
	//######################################
	//### Spezielle Argumente, die nix mit dem Kernel zu tun haben
	
	//#### aus IConfigZZZ
	@Override
	public String getPatternStringDefault() throws ExceptionZZZ{
		return IConfigRepositoryManagerRemoteJGIT.sPATTERN_DEFAULT;		
	}
	
	@Override
	public String[] getArgumentArrayDefault() throws ExceptionZZZ{
		String[] saArg = new String[9];
		saArg[0] = "-cloneto:";
		saArg[1] = "c:\\temp";
		//TODO20261224; Nein, hier soll es kein lokales Repository geben müssen, anders als beim ManterLocalJGIT
		saArg[2] = "-git";	//Merke: aus dem lokalen Repository, in der Datei .git\config kommt die remote URL 		 
		saArg[3] = "-rra";   //       dazu ist der Remote Alias wichtig, per Default ist das "origin", kann aber auch anders benannt werden.
		saArg[4] = "origin";
		saArg[5] = "-rl";
		saArg[6] = "."; //statt IConfigStarterRemoteJGIT.sPROJECT_PATH;  //Das eigene Projekt als Default
		saArg[7] = "-z";
		saArg[8] = this.getConfigFlagzJsonDefault();
	
		return saArg;
	}
	
	@Override
	public String getEclipseProjectName() throws ExceptionZZZ {
		return IWorkspaceProjectJazXJgitZZZ.sREPO_PROJECT_NAME;
	}
	
	@Override
	public String getRepositoryProjectName() throws ExceptionZZZ {
		return IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME;
	}
	

	//Merke 20260615: Besser eine Liste von Hilf-Objekt-Zeilen auch kein Enum, der Ansatz mit der einfachen Liste der Objekte läßt sich einfacher 
	//                über mehrere Projekte und Vererbungstrukturen umsetzen
	//Also nicht so etwas nutzen wie:
	//public enum LOGSTRINGFORMAT implements IEnumSetMappedStringFormatZZZ{		
	//            und darin:    STRINGTYPE01_STRING_BY_STRING("stringtype01",IStringFormatZZZ.iFACTOR_STRINGTYPE01_STRING_BY_STRING, IStringFormatZZZ.sSEPARATOR_PREFIX_DEFAULT + "[A01]", "%s",IStringFormatZZZ.iARG_STRING,  "[/A01]" + IStringFormatZZZ.sSEPARATOR_POSTFIX_DEFAULT, "Gib den naechsten Log String - sofern vorhanden - in diesem Format aus."),			

	@Override
	public List<IKernelConfigHelpLineZZZ>getHelpList() throws ExceptionZZZ{
		ArrayList<IKernelConfigHelpLineZZZ>listaReturn=new ArrayList<IKernelConfigHelpLineZZZ>();
		main:{
			//Berücksichtige dabei die Paramter aus den "Pattern" Strings
			//final static String sPATTERN4GIT_REMOTE_DEFAULT="help|h|status|commit|comment:rl:project:" + 
				//JgitStarterSSH.sPROTOCOL +"|" + JgitStarterHTTPS.sPROTOCOL + "|" + JgitStarterGIT.sPROTOCOL +"|" + "pull|fetch|push|commitPush|pat:rrh:rra:rrac:branch:";
			IKernelConfigHeaderLineZZZ objHeaderLine= new KernelConfigHeaderLineZZZ("Argumente aus: " + this.getRepositoryProjectName());
				
			IKernelConfigHelpLineZZZ objHelp=null;
			objHelp = new KernelConfigHelpLineZZZ();
			objHelp.setHeaderLine(objHeaderLine);
			listaReturn.add(objHelp);
			
			objHeaderLine= new KernelConfigHeaderLineZZZ("Argumente aus: " + IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME);		
			
			objHelp = new KernelConfigHelpLineZZZ("ssh","SSH Protokol","Nutze das SSH Protokol in der URL für Aktionen. (noch todo)");
			objHelp.setHeaderLine(objHeaderLine);
			listaReturn.add(objHelp);
			
			objHelp = new KernelConfigHelpLineZZZ("https","HTTPS Protokol","Nutze das HTTPS Protokol in der URL für Aktionen.");
			listaReturn.add(objHelp);	
			objHelp = new KernelConfigHelpLineZZZ("git","GIT Protokol","Nutze das GIT Protokol in der URL für Aktionen.");
			listaReturn.add(objHelp);	
			
			//Diese werden auch im ConflictResolver genutzt
			objHelp = new KernelConfigHelpLineZZZ("status","Status","Status des rl: Repositories");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("conflict","Konfliktauflösung","Löse den Konflikt in der angegebenen Datei auf, brücksichtige dabei per Flag übergebene Strategien.");
			listaReturn.add(objHelp);	
			objHelp = new KernelConfigHelpLineZZZ("commit","Commit","Änderungen an das lokale Repository übertragen");
			listaReturn.add(objHelp);	
			objHelp = new KernelConfigHelpLineZZZ("conflictCommit","Konflikt und Commit","Löse den Konflikt in der angegebenen Datei auf, brücksichtige dabei per Flag übergebene Strategien UND sofort die Änderungen an das lokale Repository übertragen");
			listaReturn.add(objHelp);	
			objHelp = new KernelConfigHelpLineZZZ("comment:","Kommentar","Kommentar für den Commit");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("rl:","Dateipfad","Pfad zum lokalen Repository");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("project:","Projekt","Name des Projekts im Repository");
			listaReturn.add(objHelp);
					
			//Diese sind dann nur fuer RemoteStarter
			//pull|fetch|push|commitPush|pat:rrh:rra:rrac:branch:";
			objHelp = new KernelConfigHelpLineZZZ("fetch","Fetch","Gleiche den Stand des lokalen Repositories mit dem remote Repository des Projekts ab");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("pull","Pull","Hole den Stand des remote Repositories in das lokale Repository des Projekts");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("push","Push","Schiebe den Stand des lokalen Repositories in das remote Repository des Projekts");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("CommitPush","CommitPush","Mache lokal den Commit und Schiebe den Stand des lokalen Repositories in das remote Repository des Projekts");
			listaReturn.add(objHelp);
			
			objHelp = new KernelConfigHelpLineZZZ("pat:","PersonalAccessToken","Fuer HTTPS, von GitHub vergeben. Wird aus einer Umgebungsvariablen geholt.");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("rrh:","RemoteRepositoryHost","Name des Host, z.B. github.com. Wird aus einer Umgebungsvariablen geholt.");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("rra:","RemoteRepositoryAlias","Aliasname des Repository. Siehe lokale git Konfiguration, Datei config. Z.B. Hier im Abschnitt [remote \"origin\"]\". Dann ist origin der Alias." );
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("rrac:","RemoteRepositoryAccount","Account fuer die Anmeldung und auch Teil der URL. Wird aus einer Umgebungsvariablen geholt.");
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("branch:","Branch","Branch im Repository. Möglich ist auch '*' fuer alle, bzw. den ersten gefundenen.");
			listaReturn.add(objHelp);
			
		}//end main:
		return listaReturn;
	}
	
}
