package use.jgit.upkeep;

import java.util.EnumSet;

import basic.zBasic.ExceptionZZZ;

public interface IJgitUpkeeperEnabled {
	//##### Stelle um ein enum zu definieren...
	//##### z.B. STRATEGYMERGECOFLICT...
	//public enum STRATEGYMERGECONFLICT {
	//	OURS("isours","ZZZ: Strategy - Lokale Dateien bleiben erhalten","Behalte lokale Dateien",""),
	//etc. s. IJgitResolverEnabled
	//##### END STRETAGYMERGECONFLICT DIRECT eingebunden #######################################
	
	// #############################################################
	// ### FLAGZ und FLAG - BASIS METHODEN
	// #############################################################
	public enum FLAGZLOCAL {
		DUMMYFLAGZLOCAL (1 << 0), 		
		USE_STRATEGY_MERGE_CONFLICT_OURS    (1 << 2),
		USE_STRATEGY_MERGE_CONFLICT_THEIRS (1 << 3), 
		USE_STRATEGY_MERGE_CONFLICT_NEWEST  (1 << 4),
		; //beim PULL / MERGE wird erst versucht zu Mischen. Konflikte werden danach gemäß Strategie aufgelöst was gewinnt.
		
		private final int mask;
		
		private FLAGZLOCAL(int mask) {
			this.mask = mask;
		}
		
		public int getMask() {
			return mask;
		}
	}
	
	//damit muss man nicht mehr tippen hinter dem enum .name()
	public abstract boolean getFlagLocal(FLAGZLOCAL objEnumFlag) throws ExceptionZZZ;
	public abstract boolean setFlagLocal(FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean[] setFlagLocal(FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean proofFlagLocalExists(FLAGZLOCAL objEnumFlag) throws ExceptionZZZ;
	public abstract boolean proofFlagLocalSetBefore(FLAGZLOCAL objEnumFlag) throws ExceptionZZZ;
	
	//#############################################################
	//### FLAGZCustom
	//#############################################################
	public enum FLAGZCUSTOM{
		DUMMYFLAGZCUSTOM
	}
		
	public abstract boolean getFlagCustom(FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ;
	public abstract boolean setFlagCustom(FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean[] setFlagCustom(FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean proofFlagCustomExists(FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ;
	public abstract boolean proofFlagCustomSetBefore(FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ;
		
	
	//#############################################################
	//### FLAGZ
	//#############################################################
	public enum FLAGZ{
		DUMMYFLAGZ
	}
		
	public abstract boolean getFlag(FLAGZ objEnumFlag) throws ExceptionZZZ;
	public abstract boolean setFlag(FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean[] setFlag(FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ;
	public abstract boolean proofFlagExists(FLAGZ objEnumFlag) throws ExceptionZZZ;
	public abstract boolean proofFlagSetBefore(FLAGZ objEnumFlag) throws ExceptionZZZ;
	
	
	
	
	//#######################################################################################
	// STATUS	
	//............ hier erst einmal nicht .....................
}
