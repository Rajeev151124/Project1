package com.cgsl.neura.bean;

/**
 * MsStorageLocAssgnSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsStorageLocAssgnSpTbl implements java.io.Serializable {

	// Fields

	
	//private MsStorageLocationSpTbl msStorageLocationSpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterStoreTbl	masterStoreTbl;

	

	// Property accessors

	/*public MsStorageLocationSpTbl getMsStorageLocationSpTbl() {
		return this.msStorageLocationSpTbl;
	}

	public void setMsStorageLocationSpTbl(
			MsStorageLocationSpTbl msStorageLocationSpTbl) {
		this.msStorageLocationSpTbl = msStorageLocationSpTbl;
	}*/

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	

}