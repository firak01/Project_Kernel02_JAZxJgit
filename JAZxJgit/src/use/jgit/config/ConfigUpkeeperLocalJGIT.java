package use.jgit.config;

import java.util.ArrayList;
import java.util.List;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zKernel.GetOptZZZ;
import basic.zKernel.config.help.IKernelConfigHeaderLineZZZ;
import basic.zKernel.config.help.IKernelConfigHelpLineZZZ;
import basic.zKernel.config.help.KernelConfigHeaderLineZZZ;
import basic.zKernel.config.help.KernelConfigHelpLineZZZ;
import use.jgit.JgitStarterMain;
import use.jgit.start.protocol.git.JgitStarterGIT;
import use.jgit.start.protocol.https.JgitStarterHTTPS;
import use.jgit.start.protocol.ssh.JgitStarterSSH;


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
public class ConfigUpkeeperLocalJGIT extends AbstractConfigStarterAuthentificatedJGIT implements IConfigUpkeeperJGIT{
	private static final long serialVersionUID = 5176350334837106190L;

	public ConfigUpkeeperLocalJGIT() throws ExceptionZZZ{
		super();
	}
	public ConfigUpkeeperLocalJGIT(String[] saArg) throws ExceptionZZZ {
		super(saArg); 
	} 
			
	@Override
	public String getPatternStringDefault() {
		return IConfigUpkeeperJGIT.sPATTERN_DEFAULT;
	}
	
	@Override
	public String[] getArgumentArrayDefault() {
		String[] saArg = new String[8];
		saArg[0] = "-ensureConnectionType";
		saArg[1] = "https"; 
		saArg[6] = "-z";
		saArg[7] = this.getConfigFlagzJsonDefault();
	
		return saArg;
	}
	
	//######################################
	//### Spezielle Argumente, die nix mit dem Kernel zu tun haben
		
	//### aus IConfigZZZ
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
			//final static String sPATTERN4GIT_RESOLVER_DEFAULT="help|?|status|conflict|commit|conflictCommit|rl:project:filepath:comment.";	
			IKernelConfigHeaderLineZZZ objHeaderLine=null;
			objHeaderLine= new KernelConfigHeaderLineZZZ(1, "Argumente für: " + this.getRepoProjectName());
			
			IKernelConfigHelpLineZZZ objHelp=null;
			objHelp = new KernelConfigHelpLineZZZ();
			objHelp.setHeaderLine(objHeaderLine);
			listaReturn.add(objHelp);
			
			//Diese werden auch im Starter genutzt
			objHeaderLine= new KernelConfigHeaderLineZZZ("Allgemeine Argumente aus: " + IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME);						
			objHelp = new KernelConfigHelpLineZZZ("project:","Projekt","Name des Projekts im Repository");		
			listaReturn.add(objHelp);
			objHelp = new KernelConfigHelpLineZZZ("rl:","Dateipfad","Pfad zum lokalen Repository");
			listaReturn.add(objHelp);
			
			//Nur fuer den UpkeeperLocal
			objHeaderLine= new KernelConfigHeaderLineZZZ(1,"Aktionen aus: " + IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME);
			objHelp = new KernelConfigHelpLineZZZ("ensureConnectionType","Stelle das Repository um","Repository auf angegebenen Verbindungstyp umstellen. Definierte Verbindungstypen sind: " + JgitStarterSSH.sPROTOCOL +", " + JgitStarterHTTPS.sPROTOCOL + ", " + JgitStarterGIT.sPROTOCOL);
			listaReturn.add(objHelp);
		}//end main:
		return listaReturn;
	}
	
	//### aus IConfigJGIT
	@Override
	public String getCommentDefault() throws ExceptionZZZ {
		return "Konflikt-Resolver.";
	}
		
	//### aus IConfigUpkeeperGIT
	@Override
	public String readActionEnsureConnectionType() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			String sTargetConnectionType = objOpt.readValue("ensureConnectionType");
			switch(sTargetConnectionType) {
				case JgitStarterSSH.sPROTOCOL:
					sReturn = "ensureConnectionType";
					break;
				case JgitStarterHTTPS.sPROTOCOL:
					sReturn = "ensureConnectionType";
					break;
				case JgitStarterGIT.sPROTOCOL:
					sReturn = "ensureConnectionType";
					break;				
				default:
					ExceptionZZZ ez = new ExceptionZZZ("Connection type not handled yet '" + sTargetConnectionType, iERROR_PARAMETER_VALUE, ConfigUpkeeperLocalJGIT.class, ReflectCodeZZZ.getMethodCurrentName());
					throw ez;
			}
		}//end main:		
		return sReturn;
	}	
	
	@Override
	public String readConnectionTypeEnsured() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			boolean bReturn = false;
			
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			bReturn = this.isConnectionTypeEnsuredGIT();
			if(bReturn) {
				sReturn = JgitStarterGIT.sPROTOCOL;
				break main;
			}
			
			bReturn = this.isConnectionTypeEnsuredHTTPS();
			if(bReturn) {
				sReturn = JgitStarterHTTPS.sPROTOCOL;
				break main;
			}
			
			bReturn = this.isConnectionTypeEnsuredSSH();
			if(bReturn) {
				sReturn = JgitStarterSSH.sPROTOCOL;
				break main;
			}
			
			sReturn = this.getConnectionTypeEnsuredDefault();			
		}//end main:		
		return sReturn;
	}
	
	//++++++++++++++++++++++++++++++++++++++++++++++++
	@Override
	public String getConnectionTypeEnsuredDefault() throws ExceptionZZZ{
		return "ssh";
	}
	
	
	@Override
	public boolean isConnectionTypeEnsuredSSH() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			String sReturn = objOpt.readValue("ensureConnectionType");			
			if(StringZZZ.isEmpty(sReturn)) break main;
			if(sReturn.equalsIgnoreCase(JgitStarterSSH.sPROTOCOL)) bReturn = true;
			
		}//end main:		
		return bReturn;
	}
	
	@Override
	public boolean isConnectionTypeEnsuredHTTPS() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			String sReturn = objOpt.readValue("ensureConnectionType");			
			if(StringZZZ.isEmpty(sReturn)) break main;
			if(sReturn.equalsIgnoreCase(JgitStarterHTTPS.sPROTOCOL)) bReturn = true;
			
		}//end main:		
		return bReturn;
	}
	
	@Override
	public boolean isConnectionTypeEnsuredGIT() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;

			String sReturn = objOpt.readValue("ensureConnectionType");			
			if(StringZZZ.isEmpty(sReturn)) break main;
			if(sReturn.equalsIgnoreCase(JgitStarterGIT.sPROTOCOL)) bReturn = true;
			
		}//end main:		
		return bReturn;
	}
}
