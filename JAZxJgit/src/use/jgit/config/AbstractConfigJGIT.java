package use.jgit.config;

import java.util.List;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.AbstractConfigZZZ;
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
				
	}
