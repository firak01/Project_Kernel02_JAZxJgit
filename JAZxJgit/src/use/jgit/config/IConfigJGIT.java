package use.jgit.config;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.config.IConfigZZZ;

public interface IConfigJGIT extends IConfigZZZ{
	//#################################################
	//Merke: Die Konstanten sind meist nicht final, damit sie von der konkreten Konfiguration
	//       ueberschrieben werden koennen.
	//       Final sind die fuer den Kernel selbst wichtige Konstanten
    static String sREPO_PROJECT_NAME = "Projekt_Kernel02_JAZxJgit";
    static String sECLIPSE_PROJECT_NAME = "JAZxJgit";
	
	final static String sBRANCH_DEFAULT = "master";
	final static String sBRANCH_ALL = "*";
	final static String sREPOSITORY_REMOTE_ALIAS_DEFAULT = "origin";
}
