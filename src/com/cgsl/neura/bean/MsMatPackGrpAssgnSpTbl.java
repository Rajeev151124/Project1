package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MsMatPackGrpAssgnSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsMatPackGrpAssgnSpTbl  extends ActionForm implements java.io.Serializable {

	// Fields
	private MsMaterialPackGroupSpTbl msMaterialPackGroupSpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	public MsMaterialPackGroupSpTbl getMsMaterialPackGroupSpTbl() {
		return msMaterialPackGroupSpTbl;
	}
	public void setMsMaterialPackGroupSpTbl(
			MsMaterialPackGroupSpTbl msMaterialPackGroupSpTbl) {
		this.msMaterialPackGroupSpTbl = msMaterialPackGroupSpTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	
}