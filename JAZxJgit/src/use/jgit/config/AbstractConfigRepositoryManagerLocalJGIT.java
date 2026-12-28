package use.jgit.config;

import java.io.File;
import java.util.List;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.ConfigUtilZZZ;
import basic.zBasic.util.abstractList.ListUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zKernel.GetOptZZZ;
import basic.zKernel.config.help.IKernelConfigHelpLineZZZ;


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
public abstract class AbstractConfigRepositoryManagerLocalJGIT extends AbstractConfigAuthentificatedLocalJGIT  implements IConfigRepositoryManagerLocalJGIT{ //AbstractConfigStarterLocalJGIT implements IConfigRepositoryManagerLocalJGIT{ 
	private static final long serialVersionUID = 1229381223690096548L;
	
	protected boolean bRepositoryBare = false;
	
	public AbstractConfigRepositoryManagerLocalJGIT() throws ExceptionZZZ{
		super();
	}
	public AbstractConfigRepositoryManagerLocalJGIT(String[] saArg) throws ExceptionZZZ {
		super(saArg); 
	} 
			
	//######################################
	//### Spezielle Argumente, die nix mit dem Kernel zu tun haben
	//    LOKALE KONFIGURATION
	//++++++++++++++++++++++++++++++++++++++++++

	//### aus IConfigRepositoryManagerZZZZ
	@Override
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ {
		this.bRepositoryBare = bRepositoryBare;
	}
	@Override
	public boolean isRepositoryBare() throws ExceptionZZZ {
		return this.bRepositoryBare;
	}
	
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
}
