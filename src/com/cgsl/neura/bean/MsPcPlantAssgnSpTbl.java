package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MsPcPlantAssgnSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsPcPlantAssgnSpTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private MsProfitCenterSpTbl msProfitCenterSpTbl;
	//private MsPlantSpTbl msPlantSpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterLocationTbl	masterLocationTbl;
	
	public MsProfitCenterSpTbl getMsProfitCenterSpTbl() {
		return msProfitCenterSpTbl;
	}
	public void setMsProfitCenterSpTbl(MsProfitCenterSpTbl msProfitCenterSpTbl) {
		this.msProfitCenterSpTbl = msProfitCenterSpTbl;
	}
	/*public MsPlantSpTbl getMsPlantSpTbl() {
		return msPlantSpTbl;
	}
	public void setMsPlantSpTbl(MsPlantSpTbl msPlantSpTbl) {
		this.msPlantSpTbl = msPlantSpTbl;
	}*/
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
}