package use.jgit.config;

import java.util.List;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.AbstractConfigZZZ;
import basic.zKernel.GetOptZZZ;
import basic.zKernel.config.help.IKernelConfigHelpLineZZZ;

//als Idee diese Konstanten static zu importieren
//import static use.jgit.config.IWorkspaceProjectJazXJgitZZZ.sREPO_PROJECT_NAME;
//import static use.jgit.config.IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME;

public abstract class AbstractConfigJGIT extends AbstractConfigZZZ implements IConfigJGIT{

		public AbstractConfigJGIT() throws ExceptionZZZ{
			super();
		}
		public AbstractConfigJGIT(String[] saArg) throws ExceptionZZZ {
			super(saArg); 
		} 
		
		//###############################################
		
		//### aus IConfigZZZ
		@Override
		public String getEclipseProjectNameDefault() throws ExceptionZZZ {
			return IWorkspaceProjectJazXJgitZZZ.sECLIPSE_PROJECT_NAME;//.sECLIPSE_PROJECT_NAME;
		}
		
		@Override
		public String getRepositoryProjectNameDefault() throws ExceptionZZZ {
			return IWorkspaceProjectJazXJgitZZZ.sREPO_PROJECT_NAME;
		}
		
		//Die verschiedenen Konfigurationen koennen unterschiedlichen Default PATTERN Strings haben.
		@Override 
		public abstract String getPatternStringDefault() throws ExceptionZZZ;
		
		@Override
		public abstract String[] getArgumentArrayDefault() throws ExceptionZZZ;
		
		//Gib die Hilfsinfos als String zurück
		@Override
		public abstract String createHelp() throws ExceptionZZZ;
		
		@Override
		public List<IKernelConfigHelpLineZZZ> getHelpList() throws ExceptionZZZ{
			return super.getHelpList();
		}
		
		
		//Alle JGit-Klassen haben irgendeine Action, die auszuführen ist
		@Override
		public boolean hasAction(String sAction) throws ExceptionZZZ{
			boolean bReturn = false;
			main:{
				GetOptZZZ objOpt = this.getOptObject();
				if(objOpt==null) break main;
				if(objOpt.getFlag("isLoaded")==false) break main;
				
				bReturn = objOpt.hasOption(sAction);			
			}//end main:		
			return bReturn;
		}
			
		//Merke: Action wird anhand des "Vorhandensein des Wertes dafür" bestimmt
		@Override
		public String readAction(String sAction) throws ExceptionZZZ{
			String sReturn = null;
			main:{
				GetOptZZZ objOpt = this.getOptObject();
				if(objOpt==null) break main;
				if(objOpt.getFlag("isLoaded")==false) break main;
				
				String sValue = objOpt.readValue(sAction);			
				if(sValue!=null) {
					sReturn = sAction;
				}
			}//end main:		
			return sReturn;
		}
		
		@Override
		public String readActionValue(String sAction) throws ExceptionZZZ{
			String sReturn = null;
			main:{
				GetOptZZZ objOpt = this.getOptObject();
				if(objOpt==null) break main;
				if(objOpt.getFlag("isLoaded")==false) break main;
				
				sReturn = objOpt.readValue(sAction);			
			}//end main:		
			return sReturn;
		}
	}
