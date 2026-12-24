package use.jgit.config;

import basic.zBasic.ExceptionZZZ;

public interface IConfigRepositoryManagerZZZ { //Das soll sowohl remote als auch lokal funktionieren... als nicht extends IConfigWithAuthentificationJGIT{
	//##################################
	//ist das Repository "bare", das wird für die JUnit-Tests gebraucht
	//und nicht aus einem Kommandozeilen-Argument ausgelesen
	public void isRepositoryBare(boolean bRepositoryBare) throws ExceptionZZZ;
	public boolean isRepositoryBare() throws ExceptionZZZ;
	
	public String readActionCloneTo() throws ExceptionZZZ;
}
